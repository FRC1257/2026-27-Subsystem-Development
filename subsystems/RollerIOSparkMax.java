package frc.robot.subsystems.Roller;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.Volts;

import com.revrobotics.PersistMode; 
import com.revrobotics.REVLibError; 
import com.revrobotics.RelativeEncoder; 
import com.revrobotics.ResetMode; 
import com.revrobotics.spark.ClosedLoopSlot; 
import com.revrobotics.spark.SparkBase.ControlType; 
import com.revrobotics.spark.SparkClosedLoopController; 
import com.revrobotics.spark.SparkLowLevel.MotorType; 
import com.revrobotics.spark.SparkMax; 
import com.revrobotics.spark.config.ClosedLoopConfig; 
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode; 
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.controller.SimpleMotorFeedforward; 
import edu.wpi.first.units.measure.AngularVelocity; 
import edu.wpi.first.units.measure.Voltage;

public class RollerIOSparkMax implements RollerIO { 
    private final SparkMax motor; 
    private final SparkMaxConfig config; 
    private final RelativeEncoder encoder; 
    private final SparkClosedLoopController controller; 
    private final SimpleMotorFeedforward feedforward; 
    
    private static final int ROLLER\_MOTOR\_ID = 1; 
    private static final double DEFAULT\_KP = 0.1;
    private static final double DEFAULT\_KI = 0.0; 
    private static final double DEFAULT\_KD = 0.0; 
    private static final double DEFAULT\_KS = 0.05; 
    private static final double DEFAULT\_KV = 0.12;

    public RollerIOSparkMax() {
        motor = new SparkMax(ROLLER\_MOTOR\_ID, MotorType.kBrushless); 
        encoder = motor.getEncoder(); 
        config = new SparkMaxConfig();

        config 
            .smartCurrentLimit(60) 
            .idleMode(IdleMode.kCoast) 
            .voltageCompensation(12.0) 
            .inverted(false);

       config.encoder 
            .positionConversionFactor(Math.PI \* 2.0) 
            .velocityConversionFactor((Math.PI \* 2.0) / 60.0); 
            
            config.closedLoop.pid(DEFAULT\_KP, DEFAULT\_KI, DEFAULT\_KD); 
            
            controller = motor.getClosedLoopController(); 
            feedforward = new SimpleMotorFeedforward(DEFAULT\_KS, DEFAULT\_KV); 
            
            motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
    }     
    @Override 
    public void updateInputs(RollerIOInputs inputs) {
        inputs.rollerConnected = (motor.getLastError() == REVLibError.kOk);
        inputs.rollerVoltage = Volts.of(motor.getAppliedOutput() \* motor.getBusVoltage()); 
        inputs.rollerAngularVelocity = RadiansPerSecond.of(encoder.getVelocity()); 
        inputs.rollerCurrent = Amps.of(motor.getOutputCurrent()); 
        inputs.rollerTemperature = Celsius.of(motor.getMotorTemperature()); 
    }

    @Override 
    public void setVoltage(Voltage voltage) {
        motor.setVoltage(voltage); 
    }

    @Override
    public void setVelocity(AngularVelocity velocity) { 
        double velocityRadPerSec = velocity.in(RadiansPerSecond);
        controller.setSetpoint(
            velocityRadPerSec, 
            ControlType.kVelocity, 
            ClosedLoopSlot.kSlot0, 
            feedforward.calculate(velocityRadPerSec) 
        ); 
    }

    @Override 
    public void stop() {
        motor.stopMotor(); 
    }

    @Override 
    public void setPID(double kP, double kI, double kD) {
        motor.configure(
            new SparkMaxConfig().apply(new ClosedLoopConfig().p(kP).i(kI).d(kD)), 
            ResetMode.kNoResetSafeParameters, 
            PersistMode.kPersistParameters 
        ); 
    }

    @Override 
    public void setFF(double kS, double kV) { 
        feedforward.setKs(kS); 
        feedforward.setKv(kV); 
    }

    @Override
    public void setBreakMode(boolean enabled) { 
        config.idleMode(enabled ? IdleMode.kBrake : IdleMode.kCoast); 
        motor.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters); 
    } 
}