package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

import frc.robot.util.PearadoxTalonFX.MotorData;

public class IntakeIO {
    @AutoLog
    public static class IntakeIOInputs {
    public MotorData rollerMotorData = new MotorData();
    public MotorData pivotMotorData = new MotorData();
  }
  public void updateInputs(IntakeIOInputs inputs) {}

  public void runRollersAmps(double amps, double maxDutyOut) {}

  public void runRollersVelocityTorqueCurrentFOC(double velocity, double ffAmps) {}

  public void runRollersVolts(double volts) {}

  public void runPositionDegrees(double degrees, double ffvolts) {}

  public void setPIDFF(double rollerkp, double kv, double pivotkp, double pivotkd) {}

  
}
