package frc.robot.subsystems.elevators;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Climber extends SubsystemBase {
    public ClimberIO io;

    public Climber(ClimberIO io) {
        this.io = io;
    }

    public Command runClimber(double speed) {
        return this.runEnd(
            () -> setSpeed(speed),
            this::stopElevator
        );
    }

    public Command moveToPosition(double position) {
        return this.runEnd(
            () -> setPosition(position),
            this::stopElevator
        );
    }
}
