
public class Shooter extends SubsystemBase{
    public final ShooterIO io;
    private ShooterIOInputsAutoLogged inputs = new ShooterIOInputsAutoLogged();

    public Shooter(ShooterIO io){
        this.io = io;
    }

    public enum ShooterSystemState{
        IDLE,
        RUNNING
    }

    public enum ShooterWantedState{
        IDLE,
        RUNNING
    }

    @AutoLogOutput private ShooterSystemState systemState = ShooterSystemState.IDLE;
    @AutoLogOutput private ShooterWantedState wantedState = ShooterWantedState.IDLE;

    public ShooterSystemState handleStateTransitions(){
        switch(wantedState){
            case IDLE:
            return ShooterSystemState.IDLE;
            break;
            case RUNNING:
            return ShooterSystemState.RUNNING;
            break;
            default:
            return ShooterSystemState.IDLE;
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

    public void setWantedState(ShooterWantedState wantedState){
        this.wantedState = wantedState;
    }

    public void periodic(){
        io.updateInputs(inputs);
        systemState = handleStateTransitions();
        applyStates();
    }
}