// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import org.wpilib.math.util.Units;

/**
 * Ports, limits and the numbers you tune. The physical elevator (gearing, mass, motors) is
 * simulated by the grader, not by this project; its data sheet is in README.md.
 */
public class Constants {
  public static final int MOTOR_PORT = 0;
  public static final int ENCODER_A_CHANNEL = 0;
  public static final int ENCODER_B_CHANNEL = 1;
  public static final int JOYSTICK_PORT = 0;

  /** Lowest legal goal, in meters. */
  public static final double MIN_GOAL = 0.0;
  /** Highest legal goal, in meters. The hard stop is a little higher; stay below this. */
  public static final double MAX_GOAL = 1.20;

  // Published feedforward numbers (they match the data sheet in README.md).
  public static final double ELEVATOR_KS = 0.0; // volts (V)
  public static final double ELEVATOR_KG = 0.841; // volts (V) to hold the carriage against gravity
  public static final double ELEVATOR_KV = 1.198; // volts per meter per second (V/(m/s))
  public static final double ELEVATOR_KA = 0.086; // volts per meter per second squared (V/(m/s^2))

  // Numbers you are expected to tune.
  public static final double ELEVATOR_KP = 5.0; // volts per meter of error: how hard feedback pushes
  public static final double ELEVATOR_KI = 0.0; // volts per meter-second of accumulated error
  public static final double ELEVATOR_KD = 0.0; // volts per m/s of error rate: damps the motion
  public static final double MAX_VELOCITY = 1.5; // m/s: top speed of the motion profile
  public static final double MAX_ACCELERATION = 3.0; // m/s^2: how quickly the profile speeds up

  /** Goal used by the scaffolding Robot class when the trigger is held, in meters. */
  public static final double SETPOINT = 0.75;

  public static final double ELEVATOR_DRUM_RADIUS = Units.inchesToMeters(2.0);

  // distance per pulse = (distance per revolution) / (pulses per revolution)
  //  = (2 * Pi * r) / ppr
  public static final double ELEVATOR_ENCODER_DIST_PER_PULSE =
      2.0 * Math.PI * ELEVATOR_DRUM_RADIUS / 4096;
}
