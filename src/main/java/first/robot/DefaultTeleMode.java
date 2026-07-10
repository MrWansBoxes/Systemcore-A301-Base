// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.driverstation.DefaultUserControls;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class DefaultTeleMode extends PeriodicOpMode {
  private final Robot robot;
  private final DefaultUserControls userControls;

  public DefaultTeleMode(Robot robot, DefaultUserControls userControls) {
    this.robot = robot;
    this.userControls = userControls;
  }

  @Override
  public void periodic() {

    double max;
final double MAX_RPM = 1.0; // top speed, in RPM, sign indicates direction

// POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
double axial   = -userControls.getGamepad(0).getLeftY();  // Note: pushing stick forward gives negative value
double lateral =  userControls.getGamepad(0).getLeftX();
double yaw     =  userControls.getGamepad(0).getRightX();

double frontLeftPower  = axial + lateral + yaw;
double frontRightPower = axial - lateral - yaw;
double backLeftPower   = axial - lateral + yaw;
double backRightPower  = axial + lateral - yaw;

max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
max = Math.max(max, Math.abs(backLeftPower));
max = Math.max(max, Math.abs(backRightPower));

if (max > 1.0) {
    frontLeftPower  /= max;
    frontRightPower /= max;
    backLeftPower   /= max;
    backRightPower  /= max;
}

// Convert normalized power (-1.0 to 1.0) into signed RPM (-500 to 500).
// The negations on right-side motors are carried over from the original
// setThrottle(-frontRightPower) / setThrottle(-backRightPower) calls,
// so wiring/orientation behavior is unchanged.
double frontLeftRPM  =  frontLeftPower  * MAX_RPM;
double frontRightRPM = -frontRightPower * MAX_RPM;
double backLeftRPM   =  backLeftPower   * MAX_RPM;
double backRightRPM  = -backRightPower  * MAX_RPM;

// NOTE: setRPM(...) is a placeholder name — swap in whichever method your
// robot/motor class actually exposes for a velocity/RPM setpoint.
//robot.motor0.setVelocity(frontLeftRPM);
robot.motor1.setThrottle(frontRightRPM);
robot.motor2.setThrottle(backLeftRPM);
robot.motor3.setThrottle(backRightRPM);
    
  }
}
