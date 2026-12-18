package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;

public class DriveTrain {
    private final DcMotor leftFront;
    private final DcMotor rightFront;
    private final DcMotor leftRear;
    private final DcMotor rightRear;

    public DriveTrain(DcMotor LF, DcMotor RF, DcMotor LR, DcMotor RR) {
        leftFront = LF;
        rightFront = RF;
        leftRear = LR;
        rightRear = RR;
    }

    public void drive(double stickLX, double stickLY, double stickRX) {
        // Movement - left stick
        double y = -stickLY; // negated because intake is forward
        // Rotation - right stick
        double rx = stickRX * 0.75;
        // Apply mecanum formulae to wheels, with a common denominator
        double denominator = Math.max(Math.abs(y) + Math.abs(stickLX) + Math.abs(rx), 1.0);
        double leftFrontPower = (y + stickLX + rx) / denominator;
        double leftRearPower = (y - stickLX + rx) / denominator;
        double rightFrontPower = (y - stickLX - rx) / denominator;
        double rightRearPower = (y + stickLX - rx) / denominator;

        leftFront.setPower(leftFrontPower);
        leftRear.setPower(leftRearPower);
        rightFront.setPower(rightFrontPower);
        rightRear.setPower(rightRearPower);
    }
}
