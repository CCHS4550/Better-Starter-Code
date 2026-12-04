package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLogOutput;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.indexer.Indexer.IndexerSystemState;
import frc.robot.subsystems.intake.IntakeIO.IntakeIOInputs;

public class Intake extends SubsystemBase {
    public final IntakeIO io;
    private IntakeIOInputsAutoLogged inputs = new IntakeIOInputsAutoLogged();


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

    @AutoLogOutput private IntakeSystemState systemState = IntakeSystemState.IDLE;
    @AutoLogOutput private IntakeWantedState wantedState = IntakeWantedState.IDLE;

    public IntakeSystemState handleStateTransitions(){
        switch(wantedState){
            case IDLE:
            return IntakeSystemState.IDLE;
            break;
            case INTAKE:
            return IntakeSystemState.INTAKE;
            break;
            default:
            return IntakeSystemState.IDLE;
            break;
        }
    }

    public void applyStates(){
        switch(systemState){
            case IDLE:
            io.setVoltage(0);
            break;
            case INTAKE:
            io.setVoltage(1);
            break;
            default:
            io.setVoltage(0);
            break;
        }
    }

    public void setWantedState(IntakeWantedState wantedState){
        this.wantedState = wantedState;
    }

    public void periodic(){
        io.updateInputs(inputs);
        systemState = handleStateTransitions();
        applyStates();
    }
}
