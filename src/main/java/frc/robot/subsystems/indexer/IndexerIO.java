package frc.robot.subsystems.indexer;

import org.littletonrobotics.junction.AutoLog;

public interface IndexerIO {
    @AutoLog
    public class IndexerIOInputs{
      public double indexerVoltage = 0.0;
      public double indexerSupplyCurrent = 0.0;
      public double indexerStatorCurrent = 0.0;
      public double indexerTemperature = 0.0;
      public double indexerVelocityRadPerSec = 0.0;
      public double indexerAccelRadPerSecSquared = 0.0;
    }

    default void setVoltage(double voltage){
    }

    default void updateInputs(IndexerIOInputs inputs){
    }

}
