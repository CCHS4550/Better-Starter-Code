package frc.robot.subsystems.climber;

public interface ClimberIO {

    @AutoLog
    public class ClimberIOInputs{

    }

    public default void stopClimber() {
    }

    public default void setVoltage(double volts) {
    }

    public default void setSpeed(double speed){
    }

    public default void setPosition(double position) {
    }

    public default double getPosition() {
        return 0.0;
    }
    
    public default double getVelocity(){
        return 0.0;
    }

    public default void resetEncoder() {
    }
}
