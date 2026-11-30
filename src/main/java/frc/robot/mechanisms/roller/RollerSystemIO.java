package frc.robot.subsystems.roller;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Volts;
import static edu.wpi.first.units.Units.Celsius;
import static org.wpilib.units.Units.MetersPerSecond;

import org.littletonrobotics.junction.AutoLog;
import org.wpilib.units.measure.LinearVelocity;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;

public interface RollerSystemIO { // Obinna
   
   @AutoLog
    public class RollerSystemIOInputs {
     
        public Voltage RollerSystemVoltage = Volts.of(0.0);
       
        public LinearVelocity RollerSystemVelocity = MetersPerSecond.of(0.0);
        
        public Temperature RollerSystemTemperature = Celsius.of(0.0);

        public Angle motorAngle = Radians.of(0.0);
        
        public Current motorCurrent = Amps.of(0.0);

    }

    public void updateInputs(RollerSystemIOInputs inputs) {}
    
    public void setVelocity(LinearVelocity velocity)
   
    public void setVoltage(Voltage voltage) {}
    
    public void setPID(double kp, double ki, double kd) {}

    public void setFF(double ks, double kv, double ka, double kg) {}
    
    public void stop{} {}

}