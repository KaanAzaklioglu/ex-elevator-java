// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.Elevator;
import org.wpilib.driverstation.Joystick;
import org.wpilib.framework.TimedRobot;

/**
 * Scaffolding robot: hold the trigger to raise the elevator to the setpoint, release it to go
 * back to zero. The grader does not use this class; it drives your Elevator class directly.
 */
public class Robot extends TimedRobot {
  private final Joystick joystick = new Joystick(Constants.JOYSTICK_PORT);
  private final Elevator elevator = new Elevator();

  public Robot() {}

  @Override
  public void teleopPeriodic() {
    if (joystick.getTrigger()) {
      elevator.reachGoal(Constants.SETPOINT);
    } else {
      elevator.reachGoal(0.0);
    }
  }

  @Override
  public void disabledInit() {
    elevator.stop();
  }

  @Override
  public void close() {
    elevator.close();
    super.close();
  }
}
