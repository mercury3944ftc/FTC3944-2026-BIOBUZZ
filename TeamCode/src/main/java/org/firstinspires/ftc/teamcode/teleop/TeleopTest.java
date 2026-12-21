
package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.IntakeFeeder;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.GateFeeder;

// import org.firstinspires.ftc.teamcode.subsystems.ReverseRamp;

@SuppressWarnings("unused")
@TeleOp(name = "TeleopTest")
public class TeleopTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        double distanceToGoal = 0;

        // Initialize the DC motors for each wheel
        DcMotor leftFront  = hardwareMap.get(DcMotor.class, "leftFront");
        DcMotor rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        DcMotor leftRear   = hardwareMap.get(DcMotor.class, "leftRear");
        DcMotor rightRear  = hardwareMap.get(DcMotor.class, "rightRear");
        DcMotor intake1    = hardwareMap.get(DcMotor.class, "intake1");
        DcMotor feeder1    = hardwareMap.get(DcMotor.class, "feeder1");
        DcMotorEx shooter1 = hardwareMap.get(DcMotorEx.class, "shooter1");

        // Initialize the Gate Feeder servo
        Servo gateServo = hardwareMap.get(Servo.class, "gateFeeder");

        // OLD REVERSE RAMP SERVO - DISABLED
        // Servo servo1 = hardwareMap.get(Servo.class, "servo1");

        // Reverse right side and arm motors
        leftRear.setDirection(DcMotor.Direction.REVERSE);
        leftFront.setDirection(DcMotor.Direction.REVERSE);

        // Reset encoder values
        leftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftRear.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightRear.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intake1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        feeder1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter1.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        // Tell motors to run from power level
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftRear.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightRear.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        feeder1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        // Tell wheel and mechanism motors to resist external force
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        feeder1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Initialize subsystems
        Shooter shooter = new Shooter(shooter1);
        IntakeFeeder intakeFeeder = new IntakeFeeder(intake1, feeder1);
        DriveTrain driveTrain = new DriveTrain(leftFront, rightFront, leftRear, rightRear);

        // Initialize Gate Feeder subsystem
        GateFeeder gateFeeder = new GateFeeder(gateServo);

        // OLD REVERSE RAMP SUBSYSTEM - DISABLED
        // ReverseRamp servoRamp = new ReverseRamp(servo1);

        // OLD REVERSE RAMP TOGGLE VARIABLES - DISABLED
        // boolean rampDown = false;
        // boolean lastA = false;

        // Wait for driver to press play
        waitForStart();

        if (isStopRequested()) return;

        while (!isStopRequested() && opModeIsActive()) {

            // Drivetrain controls
            driveTrain.drive(
                    -gamepad1.left_stick_x,
                    -gamepad1.left_stick_y,
                    -gamepad1.right_stick_x
            );

            // Intake and feeder controls
            if (gamepad1.right_trigger_pressed) {
                intakeFeeder.runIntake1();
            } else if (gamepad1.right_bumper) {
                intakeFeeder.runFeeder();
                intakeFeeder.runIntake1();
            } else if (gamepad1.b) {
                intakeFeeder.reverse();
            } else {
                intakeFeeder.stopFeeder();
                intakeFeeder.stopIntake1();
            }

            /*
            // OLD REVERSE RAMP CONTROLS - DISABLED

            if (gamepad1.a && !lastA) {
                rampDown = !rampDown;

                if (rampDown) {
                    servoRamp.lower();
                } else {
                    servoRamp.raise();
                }
            }

            lastA = gamepad1.a;
            */

            // Shooter controls
            if (gamepad1.left_trigger_pressed) {
                shooter.shoot(1980);
            }

            if (gamepad1.left_bumper) {
                shooter.stopShooting();
                gateFeeder.close();
            }
            if (shooter.isAtSpeed())
                gateFeeder.open();

            // Telemetry
            telemetry.addLine("****** FTC ROBOTICS 3944 DRIVING SYSTEM *****\n");

            telemetry.addData("leftFront", leftFront.getCurrentPosition());
            telemetry.addData("leftRear", leftRear.getCurrentPosition());
            telemetry.addData("rightFront", rightFront.getCurrentPosition());
            telemetry.addData("rightRear", rightRear.getCurrentPosition());

            telemetry.addData("Intake1", intake1.getCurrentPosition());
            telemetry.addData("Feeder", feeder1.getCurrentPosition());

            telemetry.addData("Shooter Left", shooter1.getCurrentPosition());
            telemetry.addData("Shooter Left RPM", shooter.getRPM());
            telemetry.addData("Shooter Coeff", shooter.getCoeff());

            telemetry.addData("Distance To Goal", distanceToGoal);

            // Gate Feeder telemetry
            telemetry.addData("Gate Position", gateServo.getPosition());

            // OLD REVERSE RAMP TELEMETRY - DISABLED
            // telemetry.addData("Ramp POS", servo1.getPosition());

            telemetry.update();
        }
    }

    @SuppressWarnings("unused")
    public double RPMFunction(double distance) {
        return distance;
    }

    @SuppressWarnings("unused")
    double distanceToPoint(Pose3D botPose) {
        double dx = botPose.getPosition().x;
        double dz = botPose.getPosition().z;

        return Math.sqrt((dx * dx) + (dz * dz));
    }

    // OLD REVERSE RAMP POSITIONS - DISABLED
    // public static final double UP = 350;
    // public static final double DOWN = -50;
}
