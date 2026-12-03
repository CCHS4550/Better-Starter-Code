package frc.robot.subsystems.intake;

import java.util.function.DoubleSupplier;

import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    public IntakeIO io;

    private final SlewRateLimiter intakeRateLimiter = new SlewRateLimiter(0.5, -10000000.0, 0);

    public Intake(IntakeIO io) {
        this.io = io;
    }

    public void stopIntake() {
        io.stopIntake();
    }

    public void setIntakeVoltage(DoubleSupplier speed) {
        double rateLimitedSpeed = intakeRateLimiter.calculate(speed.getAsDouble());
        SmartDashboard.putNumber("Intake Speed", rateLimitedSpeed);
        if (Math.abs(speed.getAsDouble()) <= 0.05) {
            io.stopIntake();
        } else {
            io.setVoltage(rateLimitedSpeed * 12.0, (rateLimitedSpeed + 0.1) * 12.0);
        }
    }

    public Command intake(DoubleSupplier speed) {
        return this.runEnd(() -> setIntakeVoltage(speed), () -> setIntakeVoltage(() -> 0));
    }

    public Command intakeForTime(double time) {
        return intake(() -> 0.4).withTimeout(time).withName("Intake For Time");
    }

    public Command halt() {
        return Commands.runOnce(this::stopIntake, this);
    }
}
