package frc.robot.subsystems.indexer;

import org.littletonrobotics.junction.AutoLogOutput;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Indexer extends SubsystemBase {
    public final IndexerIO io;
    private IndexerIOInputsAutoLogged inputs = new IndexerIOInputsAutoLogged();

    public Indexer(IndexerIO io){
        this.io = io;
    }

    public enum IndexerSystemState{
        IDLE,
        RUNNING
    }
    public enum IndexerWantedState{
        IDLE,
        RUNNING
    }

    @AutoLogOutput private IndexerSystemState systemState = IndexerSystemState.IDLE;
    @AutoLogOutput private IndexerWantedState wantedState = IndexerWantedState.IDLE;

    public IndexerSystemState handleStateTransitions(){
        switch(wantedState){
            case IDLE:
            return IndexerSystemState.IDLE;
            break;
            case RUNNING:
            return IndexerSystemState.RUNNING;
            break;
            default:
            return IndexerSystemState.IDLE;
            break;
        }
    }

    public void applyStates(){
        switch(systemState){
            case IDLE:
            io.setVoltage(0);
            break;
            case RUNNING:
            io.setVoltage(1);
            break;
            default:
            io.setVoltage(0);
            break;
        }
    }

    public void setWantedState(IndexerWantedState wantedState){
        this.wantedState = wantedState;
    }

    public void periodic(){
        io.updateInputs(inputs);
        systemState = handleStateTransitions();
        applyStates();
    }


}
