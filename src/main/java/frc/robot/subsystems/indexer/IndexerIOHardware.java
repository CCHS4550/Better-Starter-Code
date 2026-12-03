package frc.robot.subsystems.indexer;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import frc.robot.Constants;
import frc.robot.SparkMaxMotorController;

public class IndexerIOHardware implements IndexerIO {
    private final SparkMaxMotorController indexer = new SparkMaxMotorController(
        "Indexer",
        Constants.IndexerConstants.INDEXER,
        MotorType.kBrushless,
        Constants.IndexerConstants.INDEXER_REVERSED,
        IdleMode.kBrake
    );

    @Override
    public void stopIndexer() {
        indexer.set(0);
    }

    @Override
    public void setVoltage(double volts) {
        indexer.setVoltage(volts);
    }
}
