// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.Constants.LEDConstants;

/**
 * Subsystem that manages a single addressable LED strip via WPILib's AddressableLED API.
 *
 * <p>The strip is driven from a PWM port on the RoboRIO. Call one of the helper methods each
 * loop iteration to update the strip pattern, then call {@link #periodic()} (called automatically
 * by the scheduler) to push the buffer to the hardware.
 *
 * <p>WPILib AddressableLED docs:
 * https://docs.wpilib.org/en/stable/docs/software/hardware-apis/misc/addressable-leds.html
 */
public class LEDSubsystem {

  // Hardware
  private final AddressableLED m_led;
  private final AddressableLEDBuffer m_ledBuffer;

  // Rainbow state
  private int m_rainbowFirstPixelHue = 0;

  public LEDSubsystem() {
    m_led = new AddressableLED(LEDConstants.kLEDPort);
    m_ledBuffer = new AddressableLEDBuffer(LEDConstants.kLEDLength);

    m_led.setLength(m_ledBuffer.getLength());

    // Start with LEDs off so the strip is dark until a pattern is set.
    setOff();
    m_led.start();
  }

  // ---------------------------------------------------------------------------
  // Pattern helpers
  // ---------------------------------------------------------------------------

  /**
   * Sets every LED to a solid color.
   *
   * @param color the {@link Color} to display
   */
  public void setSolidColor(Color color) {
    for (int i = 0; i < m_ledBuffer.getLength(); i++) {
      m_ledBuffer.setLED(i, color);
    }
    m_led.setData(m_ledBuffer);
  }

  /**
   * Convenience overload that accepts raw 0–255 RGB values.
   *
   * @param r red (0–255)
   * @param g green (0–255)
   * @param b blue (0–255)
   */
  public void setSolidColor(int r, int g, int b) {
    for (int i = 0; i < m_ledBuffer.getLength(); i++) {
      m_ledBuffer.setRGB(i, r, g, b);
    }
    m_led.setData(m_ledBuffer);
  }

  /** Turns off all LEDs (sets them to black). */
  public void setOff() {
    setSolidColor(0, 0, 0);
  }

  /**
   * Advances the rainbow animation by one step. Call this every loop iteration to animate.
   *
   * <p>The hue is represented in the range [0, 180) (WPILib HSV convention).
   */
  public void rainbow() {
    for (int i = 0; i < m_ledBuffer.getLength(); i++) {
      // Spread the hue evenly across the strip and offset by the animation counter.
      int hue = (m_rainbowFirstPixelHue + (i * 180 / m_ledBuffer.getLength())) % 180;
      m_ledBuffer.setHSV(i, hue, 255, 128);
    }
    m_led.setData(m_ledBuffer);

    // Advance the hue offset; wraps at 180 to match WPILib's HSV range.
    m_rainbowFirstPixelHue = (m_rainbowFirstPixelHue + 3) % 180;
  }

  // ---------------------------------------------------------------------------
  // Subsystem lifecycle
  // ---------------------------------------------------------------------------

  /**
   * Called automatically every loop. Add any periodic LED logic here if needed.
   * For now this is a no-op; patterns are applied by calling the helpers above.
   */
  public void periodic() {
    // Intentionally empty — patterns push data immediately when called.
  }
}
