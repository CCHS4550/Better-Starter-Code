package frc.robot.subsystems.shooter;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import frc.robot.Constants;
import frc.robot.SparkMaxMotorController;

public class ShooterIOHardware implements ShooterIO {
    private final SparkMaxMotorController shooterTop = new SparkMaxMotorController(
        "Shooter Top",
        Constants.ShooterConstants.SHOOTER_TOP,
        MotorType.kBrushless,
        Constants.ShooterConstants.SHOOTER_TOP_REVERSED,
        IdleMode.kCoast
    );

    private final SparkMaxMotorController shooterBottom = new SparkMaxMotorController(
        "Shooter Bottom",
        Constants.ShooterConstants.SHOOTER_BOTTOM,
        MotorType.kBrushless,
        Constants.ShooterConstants.SHOOTER_BOTTOM_REVERSED,
        IdleMode.kCoast
    );

    @Override
    public void stopShooter() {
        shooterTop.set(0);
        shooterBottom.set(0);
    }

    @Override
    public void setVoltage(double volts) {
        shooterBottom.setVoltage(volts);
        shooterTop.setVoltage(volts);
    }
}
