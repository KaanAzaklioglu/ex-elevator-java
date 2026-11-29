Read only after you tried for 10 minutes.

# Hint 2: the approach

The four TODO steps, with the WPILib classes to look up:

1. Feedforward: build an `ElevatorFeedforward` from the four feedforward constants (kS, kG, kV, kA). It answers "how many volts does this motion need if the model were perfect?"
2. Feedback: build a `ProfiledPIDController` from kP, kI and kD. Its last argument is a `TrapezoidProfile.Constraints` made from the maximum velocity and maximum acceleration constants. The profile turns a far-away goal into a smooth path.
3. Legal range: clamp the goal between the minimum and maximum goal constants before you give it to the controller.
4. Output: set the goal on the controller, ask it for its output with the encoder distance, and ask the feedforward for its volts using the velocity of the controller's current profile setpoint. Add the two and send the sum with `motor.setVoltage(...)`.

The feedforward here is the single-velocity form: you give it one velocity (the profile setpoint's velocity). The profile setpoint velocity is the speed the profile wants right now, and it is the right thing to feed the feedforward.

After this works, tune kP, kD and the profile limits and watch the score table.
