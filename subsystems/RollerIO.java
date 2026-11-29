package frc.robot.subsystems.Roller;

import static edu.wpi.first.units.Units.Amps; 
import static edu.wpi.first.units.Units.Celsius; 
import static edu.wpi.first.units.Units.RadiansPerSecond; 
import static edu.wpi.first.units.Units.Volts; 

import edu.wpi.first.units.measure.AngularVelocity; 
import edu.wpi.first.units.measure.Current; 
import edu.wpi.first.units.measure.Temperature; 
import edu.wpi.first.units.measure.Voltage; 
import org.littletonrobotics.junction.AutoLog; 

public interface RollerIO { 
    
    @AutoLog 
    public static class RollerIOInputs { 
        public boolean rollerConnected = false; 
        public Voltage rollerVoltage = Volts.of(0.0);
        public AngularVelocity rollerAngularVelocity = RadiansPerSecond.of(0.0);
        public Current rollerCurrent = Amps.of(0.0); 
        public Temperature rollerTemperature = Celsius.of(0.0); 
    } 
    
    public default void updateInputs(RollerIOInputs inputs) {} 
    
    public default void setVoltage(Voltage voltage) {} 
    
    public default void setVelocity(AngularVelocity velocity) {} 
    
    public default void stop() {} 
    
    public default void setPID(double kP, double kI, double kD) {} 
    
    public default void setFF(double kS, double kV) {} 
    
    public default void setBreakMode(boolean enabled) {} 
}