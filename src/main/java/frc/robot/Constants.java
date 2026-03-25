// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static final). Do not put anything functional in this class.
 */
public final class Constants {

  public static final class LEDConstants {
    /** PWM port on the RoboRIO that the LED data line is connected to. */
    public static final int kLEDPort = 9;

    /** Total number of LEDs in the strip. */
    public static final int kLEDLength = 30;
  }
}
