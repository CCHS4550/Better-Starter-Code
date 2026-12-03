package frc.robot.subsystems.shooter;

import java.util.function.DoubleSupplier;

import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    public ShooterIO io;

    private final SlewRateLimiter shooterSlewRateLimiter = new SlewRateLimiter(0.5, -1, 0);

    public Shooter(ShooterIO io) {
        this.io = io;
    }

    public void stopShooter() {
        io.stopShooter();
    }

    public void setShooterVoltage(double speed) {
        io.setVoltage(speed * 12.0);
    }

    public Command shoot(DoubleSupplier speed) {
        return this.runEnd(
            () -> setShooterVoltage(shooterSlewRateLimiter.calculate(speed.getAsDouble())),
            () -> setShooterVoltage(0)
        );
    }

    public Command shootForTime(double speed, double seconds) {
        return shoot(() -> speed).withTimeout(seconds);
    }

    public Command rev() {
        return this.run(() -> setShooterVoltage(1));
    }

    public Command halt() {
        return Commands.runOnce(this::stopShooter, this);
    }
}
