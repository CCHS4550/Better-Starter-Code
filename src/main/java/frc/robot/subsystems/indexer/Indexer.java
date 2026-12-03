package frc.robot.subsystems.indexer;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Indexer extends SubsystemBase {
    public IndexerIO io;

    public Indexer(IndexerIO io) {
        this.io = io;
    }

    public void stopIndexer() {
        io.stopIndexer();
    }

    public void setIndexerVoltage(double speed) {
        io.setVoltage(speed * 12.0);
    }

    public Command index(DoubleSupplier speed) {
        return this.runEnd(() -> setIndexerVoltage(speed.getAsDouble()), () -> setIndexerVoltage(0)).withName("Index");
    }

    public Command indexForTime(double speed, double seconds) {
        return index(() -> speed).withTimeout(seconds);
    }
}
