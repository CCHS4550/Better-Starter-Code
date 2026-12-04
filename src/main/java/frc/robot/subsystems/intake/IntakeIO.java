package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
    @AutoLog
    public class IntakeIOInputs{
      public double spinnerIntakeVoltage = 0.0;
      public double spinnerIntakeSupplyCurrent = 0.0;
      public double spinnerIntakeStatorCurrent = 0.0;
      public double spinnerIntakeTemperature = 0.0;
      public double spinnerIntakeVelocityRadPerSec = 0.0;
      public double spinnerIntakeAccelRadPerSecSquared = 0.0;
    }

    default void setVoltage(double voltage){
    }

    default void updateInputs(IntakeIOInputs inputs){
    }
}
