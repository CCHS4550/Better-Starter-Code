package frc.robot.subsystems.intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    public IntakeIO io;

    public Intake(IntakeIO io){
        this.io = io;
    }

    public enum IntakeWantedState{
        IDLE,
        INTAKE
    }

    public enum IntakeSystemState{
        IDLE,
        INTAKE
    }

    
}
