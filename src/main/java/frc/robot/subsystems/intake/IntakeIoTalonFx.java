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

public abstract class IntakeIoTalonFx{
    protected final PearadoxTalonFX roller1;
    protected final PearadoxTalonFX PIVOT;
    protected final PearadoxTalonFX roller3;

    private TalonFXConfiguration


    public IntakeIoTalonFx() {
        roller1 = 
            new PearadoxTalonFX(intakeConstraints.ROLLER_ID_1, rollerConfigs, Compeartment.INTAKE_ROLLER_1);

        PIVOT = new PearadoxTalonFX(intakeConstraints.ROLLER_ID_2);
        roller3 = new PearadoxTalonFX(intakeConstraints.ROLLER_ID_3);
   
    }
        roller3.setControl(new Follower(roller1.getDeviceID()));

    private void configureRoller(PearadoxTalonFX talon, TalonFXConfiguration config) {
        PhoenixUtil.checkError(talon.getConfigurator().apply(config), "Failed to apply config to TalonFX " + talon.getDeviceID());
        talon.setInverted(false);
        talon.setMotorAlignment(MotorAlignmentValue.Clockwise_Positive);
        talon.setNeutralMode(com.ctre.phoenix6.signals.NeutralModeValue.Coast);
    

    }
    public void updateInputs(IntakeIOInputs inputs) {
        Compeartment intakeComp = Compeartment.Intake;
        roller1.updateInputs(intakeComp);
        PIVOT.updateInputs(intakeComp);
        roller3.updateInputs(intakeComp);
    }
    public void runRollerAmps(double amps) {
        PIVOT.setControl(new torqueCurrentFOC(amps));
        roller1.setControl(new TorqueCurrentFOC(amps));
        roller3.setControl(new Follower(roller1.getDeviceID()));
    }

    public void runRollerVolts(double volts) {
        PIVOT.setControl(new VoltageOut(volts));
        roller1.setControl(new VoltageOut(volts));
        roller3.setControl(new Follower(roller1.getDeviceID()));
    }

    public void runRollerVelocity(double velocity) {
        PIVOT.setControl(new VelocityTorqueCurrentFOC(velocity));
        roller1.setControl(new VelocityTorqueCurrentFOC(velocity));
        roller3.setControl(new Follower(roller1.getDeviceID()));
    }

    public void runRollerPosition(double position) {
        PIVOT.setControl(new PositionVoltage(position, 0));
        roller1.setControl(new PositionVoltage(position, 0));
        roller3.setControl(new Follower(roller1.getDeviceID()));
    }

    public void stopRoller() {
        PIVOT.setControl(new VoltageOut(0));
        roller1.setControl(new VoltageOut(0));
        roller3.setControl(new Follower(roller1.getDeviceID()));
    }

    public void runRollersVelocityTorqueCurrentFOC(double velocity, double torque, double current) {
        PIVOT.setControl(new VelocityTorqueCurrentFOC(velocity, torque, current));
        roller1.setControl(new VelocityTorqueCurrentFOC(velocity, torque, current));
        roller3.setControl(new Follower(roller1.getDeviceID()));
    }

    }



