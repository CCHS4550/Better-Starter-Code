package frc.robot.subsystems.intake;

public interface IntakeIO {
    public default void stopIntake() {
    }

    public default void setVoltage(double frontVolts, double backVolts) {
    }
}
