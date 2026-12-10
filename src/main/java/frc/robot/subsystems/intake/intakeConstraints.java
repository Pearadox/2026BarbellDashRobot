// Motor 3 isn't used

package frc.robot.subsystems.intake;

//import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.util.Units;


import java.util.Map;

public class intakeConstraints {    public static enum IntakeState {
        STOWED,
        DEPLOYED,
        INTAKING,
        OUTTAKING,
        
    }
    public static final int x = 1; //Place holder value until intake is ready

     public static final double PIVOT_GEAR_RATIO = (38.0 / 12.0) * (50.0 / 16.0) * (44.0 / 12.0); // Pivot Degrees
    public static record StateConfig(double angleDeg, double voltage) {
        public static final Map<IntakeState, StateConfig> INTAKE_STATE_MAP = 
            Map.of(
            IntakeState.STOWED, new StateConfig(0, 0),
            IntakeState.DEPLOYED, new StateConfig(100, 0),
            IntakeState.INTAKING, new StateConfig(100, 5.0), // 4V
            IntakeState.OUTTAKING, new StateConfig(100, -5.0)); // -4V
            
            
    }
    public static final int ROLLER_ID_1 = x; // ROLLER MOTOR

    public static final int ROLLER_ID_1_current_supply = x;

    public static final int ROLLER_ID_3 = x; // SECOND ROLLER MOTOR

    public static final int ROLLER_ID_3_current_supply = x;

    public static final int ROLLER_ID_2 = x; // PIVOT MOTOR

    public static final int ROLLER_ID_2_CURRENT_SUPPLY = x;
    // roller constants

    public static final double LENGTH_METERS = x;
    public static final double MASS_KG = x;
    

    public static final double SIM_STARTING_ANGLE_RADS = Units.degreesToRadians(0);
    public static final double SIM_MIN_ANGLE_RADS = Double.NEGATIVE_INFINITY;
    public static final double SIM_MAX_ANGLE_RADS = Double.POSITIVE_INFINITY;

     // Sim stuff
 

    public static final TalonFXConfiguration getRollerConfigTalonFX1() {
        TalonFXConfiguration config = new TalonFXConfiguration();

        config.CurrentLimits.SupplyCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimit = ROLLER_ID_1_current_supply;


        config.Slot0.kP = 0.1;
        config.Slot0.kI = 0.0;
        config.Slot0.kD = 0.0;
    // ROLLER_SLOT0_CONFIGS.kV = 0.12;


        config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        return config;
    }
    public static final TalonFXConfiguration getPivotConfigTalonFX2() {
        TalonFXConfiguration config = new TalonFXConfiguration();

        config.CurrentLimits.SupplyCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimit = ROLLER_ID_2_CURRENT_SUPPLY;

        config.Slot0.kP = 0.1;
        config.Slot0.kI = 0.0;
        config.Slot0.kD = 0.0;
        return config;
    }
    public static final TalonFXConfiguration getRollerConfigTalonFX3() {
        TalonFXConfiguration config = new TalonFXConfiguration();

        config.CurrentLimits.SupplyCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimit = ROLLER_ID_3_current_supply;

        config.Slot0.kP = 0.1;
        config.Slot0.kI = 0.0;
        config.Slot0.kD = 0.0;
        return config;
    }
}
