package frc.robot.subsystems.intake;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.util.Units;
import frc.robot.subsystems.intake.intakeConstraints.IntakeState;

import java.util.Map;

public class intakeConstraints {
    public static enum IntakeState {
        STOWED,
        DEPLOYED,
        INTAKING,
        OUTTAKING,
        FLOW_STATE, // intake stowed but rollers still moving
    }
}

    public static record StateConfig(double angleDeg, double voltage) {
        public static final Map<IntakeState, StateConfig> INTAKE_STATE_MAP = 
            Map.of(
            IntakeState.STOWED, new StateConfig(0, 0),
            IntakeState.DEPLOYED, new StateConfig(100, 0),
            IntakeState.INTAKING, new StateConfig(100, 5.0), // 4V
            IntakeState.OUTTAKING, new StateConfig(100, -5.0), // -4V
            IntakeState.FLOW_STATE, new StateConfig(0, 4.0));
            
    }
