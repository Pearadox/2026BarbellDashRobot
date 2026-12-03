package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

import frc.robot.util.PearadoxTalonFX.MotorData;

public class IntakeIO {
    @AutoLog
    public static class IntakeIOInputs {
    public MotorData rollerMotorData = new MotorData();
    public MotorData pivotMotorData = new MotorData();
  }

}
