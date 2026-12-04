
public interface ShooterIO{

    @AutoLog
    public class ShooterIOInputs{
      public double spinnerIntakeVoltage = 0.0;
      public double spinnerIntakeSupplyCurrent = 0.0;
      public double spinnerIntakeStatorCurrent = 0.0;
      public double spinnerIntakeTemperature = 0.0;
      public double spinnerIntakeVelocityRadPerSec = 0.0;
      public double spinnerIntakeAccelRadPerSecSquared = 0.0;
    }

    public default void setVoltage(double voltage){
    }

    public default void updateInputs(){
    }

}