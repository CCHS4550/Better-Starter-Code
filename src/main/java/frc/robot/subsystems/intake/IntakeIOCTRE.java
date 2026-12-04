package frc.robot.subsystems.intake;

import java.util.function.DoubleSupplier;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;



public class IntakeIOCTRE implements IntakeIO{
    
    private TalonFX IntakeMotorOne;
    private TalonFX IntakeMotorTwo;

    //One
    private final StatusSignal<Voltage> AppliedVoltsOne;
    private final StatusSignal<Current> SupplyCurrentAmpsOne;
    private final StatusSignal<Current> StatorCurrentAmpsOne;
    private final StatusSignal<AngularVelocity> VelocityRotationsPerSecOne;
    private final StatusSignal<AngularAcceleration> AccelerationRotationsPerSecSquaredOne;
    private final StatusSignal<Temperature> MotorTempOne;
    //Two
    private final StatusSignal<Voltage> AppliedVoltsTwo;
    private final StatusSignal<Angle> PosRotTwo;
    private final StatusSignal<Current> SupplyCurrentAmpsTwo;
    private final StatusSignal<Current> StatorCurrentAmpsTwo;
    private final StatusSignal<AngularVelocity> VelocityRotationsPerSecTwo;
    private final StatusSignal<AngularAcceleration> AccelerationRotationsPerSecSquaredTwo;
    private final StatusSignal<Temperature> MotorTempTwo;

    
    
    public IntakeIOCTRE(){

        TalonFX IntakeMotorOne = new TalonFX();
        TalonFX IntakeMotorTwo = new TalonFX();
        final SlewRateLimiter intakRateLimiter = new SlewRateLimiter(0.5, -10000000.0, 0);



    }
    
    @Override
    public void updateInputs(){
        BaseStatusSignal.refreshAll(
        AppliedVoltsTwo,
        AccelerationRotationsPerSecSquaredTwo,
        StatorCurrentAmpsTwo,
        VelocityRotationsPerSecTwo,
        PosRotTwo,
        MotorTempTwo);

    inputs.IntakeVoltageTwo = AppliedVoltsTwo.getValueAsDouble();
    inputs.PosRadiansTwo =
        PosRotTwo.getValueAsDouble()
            * Constants.IntakeConstants.EXTENSION_POSITION_COEFFICIENT;
    inputs.IntakeSupplyCurrentTwo = SupplyCurrentAmpsTwo.getValueAsDouble();
    inputs.IntakeStatorCurrentTwo = StatorCurrentAmpsTwo.getValueAsDouble();
    inputs.IntakeVelocityRadPerSecTwo =
        VelocityRotationsPerSecTwo.getValueAsDouble()
            * Constants.IntakeConstants.EXTENSION_POSITION_COEFFICIENT; // Update with constant
    inputs.IntakeAccelRadPerSecSquaredTwo =
        VelocityRotationsPerSecTwo.getValueAsDouble()
            * Constants.IntakeConstants.EXTENSION_POSITION_COEFFICIENT;
    inputs.IntakeTemperatureTwo = MotorTempTwo.getValueAsDouble();

    BaseStatusSignal.refreshAll(
        AppliedVoltsOne,
        SupplyCurrentAmpsOne,
        StatorCurrentAmpsOne,
        VelocityRotationsPerSecOne,
        AccelerationRotationsPerSecSquaredOne,
        MotorTempOne);

    inputs.spinnerIntakeVoltageOne = AppliedVoltsOne.getValueAsDouble();
    inputs.spinnerIntakeSupplyCurrentOne = SupplyCurrentAmpsOne.getValueAsDouble();
    inputs.spinnerIntakeStatorCurrentOne = StatorCurrentAmpsOne.getValueAsDouble();
    inputs.spinnerIntakeVelocityRadPerSecOne =
        Units.rotationsToRadians(
            spinnerVelocityRotationsPerSecOne.getValueAsDouble()); // Update with constant
    inputs.IntakeAccelRadPerSecSquaredOne =
        Units.rotationsToRadians(AccelerationRotationsPerSecSquaredOne.getValueAsDouble());
    inputs.spinnerIntakeTemperature = MotorTempOne.getValueAsDouble();




    }
    
    
    
    
    @Override
    
    
    public void setIntakeVoltage(DoubleSupplier speed) {
                double rateLimitedSpeed = intakRateLimiter.calculate(speed.getAsDouble());
                SmartDashboard.putNumber("Speed", rateLimitedSpeed);
                if (Math.abs(speed.getAsDouble()) <= 0.05) {
                        IntakeMotorOne.set(0);
                        IntakeMotorTwo.set(0);
                } else {
                        IntakeMotorOne.setVoltage(rateLimitedSpeed * 12);
                        IntakeMotorTwo.setVoltage((rateLimitedSpeed + 0.1) * 12);
                }
        }
    
    




}
