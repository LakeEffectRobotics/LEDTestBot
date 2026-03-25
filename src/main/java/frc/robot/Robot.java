// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.subsystems.LEDSubsystem;

/**
 * LED test robot. Each robot mode demonstrates a different LED pattern so the
 * strip can be visually verified in the field.
 *
 * <p>Mode legend:
 * <ul>
 *   <li>Disabled  → LEDs off (black)
 *   <li>Autonomous → solid green
 *   <li>Teleop    → solid FRC-206 purple
 *   <li>Test      → animated rainbow
 * </ul>
 */
public class Robot extends TimedRobot {

  private final LEDSubsystem m_leds = new LEDSubsystem();

  // -------------------------------------------------------------------------
  // Robot-wide periodic (runs every loop before mode-specific periodics)
  // -------------------------------------------------------------------------

  @Override
  public void robotPeriodic() {
    m_leds.periodic();
  }

  // -------------------------------------------------------------------------
  // Disabled — LEDs off
  // -------------------------------------------------------------------------

  @Override
  public void disabledInit() {
    m_leds.setOff();
  }

  @Override
  public void disabledPeriodic() {}

  // -------------------------------------------------------------------------
  // Autonomous — solid green to indicate auto is running
  // -------------------------------------------------------------------------

  @Override
  public void autonomousInit() {
    m_leds.setSolidColor(Color.kGreen);
  }

  @Override
  public void autonomousPeriodic() {}

  // -------------------------------------------------------------------------
  // Teleop — solid team-color purple
  // -------------------------------------------------------------------------

  @Override
  public void teleopInit() {
    // FRC 206 purple: approximately (75, 0, 130)
    m_leds.setSolidColor(75, 0, 130);
  }

  @Override
  public void teleopPeriodic() {}

  // -------------------------------------------------------------------------
  // Test — animated rainbow (called every 20 ms to advance the animation)
  // -------------------------------------------------------------------------

  @Override
  public void testInit() {
    // First frame of the rainbow
    m_leds.rainbow();
  }

  @Override
  public void testPeriodic() {
    m_leds.rainbow();
  }

  // -------------------------------------------------------------------------
  // Simulation stubs
  // -------------------------------------------------------------------------

  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
