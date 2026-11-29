// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.rotation.Encoder;

/**
 * Elevator subsystem. Your job: fill in the four TODO markers below so the carriage reaches a goal
 * and holds it. Run {@code ./gradlew test} for a quick check, {@code ./gradlew grade} for a score.
 */
public class Elevator implements AutoCloseable {
  // TODO(1) Build an ElevatorFeedforward from the four feedforward constants in Constants
  //         (ELEVATOR_KS, ELEVATOR_KG, ELEVATOR_KV, ELEVATOR_KA) and keep it in a field here.

  // TODO(2) Build a ProfiledPIDController from ELEVATOR_KP, ELEVATOR_KI and ELEVATOR_KD, with
  //         TrapezoidProfile.Constraints made from MAX_VELOCITY and MAX_ACCELERATION, and keep it
  //         in a field here.

  private final Encoder encoder =
      new Encoder(Constants.ENCODER_A_CHANNEL, Constants.ENCODER_B_CHANNEL);
  private final PWMSparkMax motor = new PWMSparkMax(Constants.MOTOR_PORT);

  /** Subsystem constructor. */
  public Elevator() {
    encoder.setDistancePerPulse(Constants.ELEVATOR_ENCODER_DIST_PER_PULSE);
  }

  /**
   * Run the control loop for one 20 ms step: move toward the goal and hold it there. The grader
   * calls this every step with the current goal.
   *
   * @param goalMeters the height to reach, in meters
   */
  public void reachGoal(double goalMeters) {
    // TODO(3) Keep the goal inside the legal range (Constants.MIN_GOAL to Constants.MAX_GOAL)
    //         before you use it. A clamp does this in one line.

    // TODO(4) Ask your profiled controller for its output at the encoder distance, add the
    //         feedforward for the profile's current velocity, and send the sum to the motor with
    //         motor.setVoltage(...).

    // Placeholder so the project compiles: commands 0 volts until you finish the last step.
    motor.setVoltage(0.0);
  }

  /** Stop the motor output. */
  public void stop() {
    motor.setThrottle(0.0);
  }

  /** Already done for you: frees the motor and encoder so the grader can build a fresh Elevator. */
  @Override
  public void close() {
    encoder.close();
    motor.close();
  }
}
