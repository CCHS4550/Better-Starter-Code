package frc.robot.subsystems.intake;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import frc.robot.Constants;
import frc.robot.SparkMaxMotorController;

public class IntakeIOHardware implements IntakeIO {
    private final SparkMaxMotorController intakeBack = new SparkMaxMotorController(
        "Intake Top",
        Constants.IntakeConstants.INTAKE_BACK,
        MotorType.kBrushless,
        Constants.IntakeConstants.INTAKE_BACK_REVERSED,
        IdleMode.kBrake
    );

    private final SparkMaxMotorController intakeFront = new SparkMaxMotorController(
        "Intake Bottom",
        Constants.IntakeConstants.INTAKE_FRONT,
        MotorType.kBrushless,
        Constants.IntakeConstants.INTAKE_FRONT_REVERSED,
        IdleMode.kBrake
    );

    @Override
    public void stopIntake() {
        intakeFront.set(0);
        intakeBack.set(0);
    }

    @Override
    public void setVoltage(double frontVolts, double backVolts) {
        intakeFront.setVoltage(frontVolts);
        intakeBack.setVoltage(backVolts);
    }
}
