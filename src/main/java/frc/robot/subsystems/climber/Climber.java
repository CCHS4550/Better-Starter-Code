package frc.robot.subsystems.climber;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Climber extends SubsystemBase {
    public ClimberIO io;
    private ClimberIOInputsAutoLogged inputs = new ClimberIOInputsAutoLogged();

    public Climber(ClimberIO io) {
        this.io = io;
    }

    public enum ClimberWantedState{
        IDLE,
        RUNNING
    }

    public enum ClimberSystemState{
        IDLE,
        RUNNING
    }

    @AutoLogOutput private ClimberSystemState systemState = ClimberSystemState.IDLE;
    @AutoLogOutput private ClimberWantedState wantedState = ClimberWantedState.IDLE;

    public ClimberSystemState handleStateTransitions(){
        switch(wantedState){
            case IDLE:
            return ClimberSystemState.IDLE;
            break;
            case RUNNING:
            return ClimberSystemState.RUNNING;
            break;
            default:
            return ClimberSystemState.IDLE;
            break;
        }
    }

    public void applyStates(){
        switch(systemState){
            case IDLE:
            io.setVoltage(0);
            io.setPosition(0);
            break;
            case RUNNING:
            io.setVoltage(1);
            io.setPosition(1);
            io.setSpeed(1);
            break;
            default:
            io.setVoltage(0);
            io.setPosition(0);
            break;
        }
    }

    public void setWantedState(ClimberWantedState wantedState){
        this.wantedState = wantedState;
    }

    public void periodic(){
        io.updateInputs(inputs);
        systemState = handleStateTransitions();
        applyStates();
    }

}
