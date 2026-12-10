package frc.robot.subsystems.intake;


import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.TorqueCurrentFOC;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import edu.wpi.first.math.util.Units;
import frc.robot.util.PearadoxTalonFX;
import frc.robot.util.EnergyTracker.Compeartment;
import frc.robot.util.PhoenixUtil;

public abstract class IntakeIOTalonFX{
    protected final PearadoxTalonFX roller1;
    protected final PearadoxTalonFX pivot;
    protected final PositionVoltage pivotPositionControl;
    protected final VelocityTorqueCurrentFOC rollerVelocityControl;
    protected final TorqueCurrentFOC rollerTorqueControl;
    protected final VoltageOut rollerVoltage;
    
    private TalonFXConfiguration rollerConfig1;
    private TalonFXConfiguration pivotConfig1;


protected IntakeIOTalonFX() {

    pivotConfig1 = intakeConstraints.getRollerConfigTalonFX1();
    rollerConfig1 = intakeConstraints.getPivotConfigTalonFX2();
    roller1 = 
        new PearadoxTalonFX(
            intakeConstraints.ROLLER_ID_1, rollerConfig1, Compeartment.INTAKE);

    pivot = new PearadoxTalonFX(
            intakeConstraints.ROLLER_ID_2, pivotConfig1, Compeartment.INTAKE);

    pivotPositionControl = new PositionVoltage(0);
    rollerVelocityControl = new VelocityTorqueCurrentFOC(0);
    rollerTorqueControl = new TorqueCurrentFOC(0);
    rollerVoltage = new VoltageOut(0);
    }
    protected void updateInputs(InputIoInputs imputs){
        inputs.roller1MoterData = roller1.getData();

        inputs.pivotMoterData = pivot.getData();
    }

    protected void runRollerAmps(double amps, double MaxDutyOut) {
        roller1.setControl(rollerVelocityControl.withVelocity(amps).withMaxDutyCycle(MaxDutyOut));
    }

    public void runRollertorque(double torque, double MaxDutyOut) {
        roller1.setControl(rollerTorqueControl.withTorque(torque).withMaxDutyCycle(MaxDutyOut));
    }
    public void rollerVoltage(double voltage, double MaxDutyOut) {
        roller1.setControl(rollerVoltage.withVoltage(voltage).withMaxDutyCycle(MaxDutyOut));
    }

    public void pivotPositionDegrees(double degrees, double MaxDutyOut) {
        pivot.setControl(pivotPositionControl.withPosition(Units.degreesToRadians(degrees)).withMaxDutyCycle(MaxDutyOut));
    }

    public void setPIDF(double kP, double kI, double kD, double kF) {
        rollerConfig1.Slot0.kP = kP;
        rollerConfig1.Slot0.kD = kD;

        pivotConfig1.Slot0.kP = kP;
        pivotConfig1.Slot0.kD = kD;




        PhoenixUtil.tryUntilOk(5, () -> roller1.getConfigurator().apply(rollerConfig1));
        PhoenixUtil.tryUntilOk(5, () -> pivot.getConfigurator().apply(pivotConfig1));
    }


}
