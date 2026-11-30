package frc.robot.mechanisms.roller;
 
public class Roller extends Mechanism { // Obinna
    private final RollerIO io;
    private RollerIOInputs = new RollerIoInputs();


    public Roller(RollerIO io) {
        this.io = io;

        Scheduler.getDefault().addPeriodic(() -> {
            io.updateInputs(inputs);
        });

    }
    

    private NeedsNameBuilderStage runVoltageCommand(Supplier<Voltage> volts) {
        return runRepeatedly(() -> io.setVoltage(volts.get()));
    }

    private NeedsNameBuilderStage runVelocityCommand(Supplier<velocity> velocity) {
        return runRepeatedly(() -> io.setVelocity(velocity.get()));
    }


    private Command runIntake() {
        return runVoltageCommand(() -> RollersConstants.INTAKE_VOLTAGE)
                .named("Rollers/Intake");
    
    }

    public Command runEject() {
        return runVoltageCommand(() -> RollersConstants.EJECT_VOLTAGE)
                .named("Rollers/Eject");
    }

    public Command runIdle() {
        return runVoltageCommand(() -> RollersConstants.IDLE_VOLTAGE)
                .named("Rollers/Idle");
    }

}
