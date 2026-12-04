package frc.robot.subsystems.intake;

import java.util.function.DoubleSupplier;

public interface IntakeIO {
    public static class inputs {
    // IntakeMotorOne
    public double IntakeVoltageOne = 0.0;
    public double IntakeSupplyCurrentOne = 0.0;
    public double IntakeStatorCurrentOne = 0.0;
    public double IntakeTemperatureOne = 0.0;

    public double IntakeVelocityRadPerSecOne = 0.0;
    public double sIntakeAccelRadPerSecSquaredOne = 0.0;

    // IntakeMotorTwo
    public double IntakeVoltageTwo = 0.0;
    public double PosRadiansTwo;
    public double IntakeSupplyCurrentTwo = 0.0;
    public double IntakeStatorCurrentTwo = 0.0;
    public double IntakeTemperatureTwo = 0.0;

    public double IntakeVelocityRadPerSecTwo = 0.0;
    public double IntakeAccelRadPerSecSquaredTwo = 0.0;
  }


    public default void updateInputs(){

    }

    public default void setIntakeVoltage(DoubleSupplier speed) {

    }
    

}
