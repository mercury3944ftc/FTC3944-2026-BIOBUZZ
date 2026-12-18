package org.firstinspires.ftc.teamcode.auton;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "FullAuton")
public class FullAuton extends LinearOpMode {

    // ---- Tuning constants  ----
    // Encoder ticks to travel one foam mat tile. Measure by driving one tile and reading the encoder.
    private static final int TICKS_PER_TILE = 1000;
    // Encoder ticks each side moves for a 90-degree turn. Tune until the robot faces the next section.
    private static final int TICKS_PER_90_TURN = 500;
    private static final double DRIVE_POWER = 0.4;
    private static final double TURN_POWER = 0.4;

    // Path: straight segments and turns, in order
    private static final int FORWARD_TILES_1 = 4;   // straight up the long column
    private static final int FORWARD_TILES_2 = 1;   // final short run after the turn

    private DcMotor leftFront,rightFront, leftRear, rightRear;

    @Override
    public void runOpMode() {
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        leftFront  = hardwareMap.get(DcMotor.class, "leftFront");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        leftRear   = hardwareMap.get(DcMotor.class, "leftRear");
        rightRear  = hardwareMap.get(DcMotor.class, "rightRear");

        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftRear.setDirection(DcMotor.Direction.REVERSE);

        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        resetEncoders();

        telemetry.addData("Status", "Ready - press Play");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            driveTiles(FORWARD_TILES_1);
        }
        if (opModeIsActive()) {
            turnRight90();
        }
        if (opModeIsActive()) {
            driveTiles(FORWARD_TILES_2);
        }

        stopDrive();
        telemetry.addData("Status", "Path complete");
        telemetry.update();
    }

    // Drive straight forward a number of tiles
    private void driveTiles(int tiles) {
        int ticks = tiles * TICKS_PER_TILE;
        runToTarget(ticks, ticks, ticks, ticks, DRIVE_POWER);
    }

    // Turn right 90 degrees in place: left side forward, right side backward
    private void turnRight90() {
        runToTarget(TICKS_PER_90_TURN, -TICKS_PER_90_TURN,
                TICKS_PER_90_TURN, -TICKS_PER_90_TURN, TURN_POWER);
    }

    // Move each motor to its target position and wait until all finish
    private void runToTarget(int lf, int rf, int lr, int rr, double power) {
        resetEncoders();

        leftFront.setTargetPosition(lf);
        rightFront.setTargetPosition(rf);
        leftRear.setTargetPosition(lr);
        rightRear.setTargetPosition(rr);

        leftFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftFront.setPower(Math.abs(power));
        rightFront.setPower(Math.abs(power));
        leftRear.setPower(Math.abs(power));
        rightRear.setPower(Math.abs(power));

        while (opModeIsActive() && (leftFront.isBusy() || rightFront.isBusy()
                || leftRear.isBusy() || rightRear.isBusy())) {
            telemetry.addData("LF", leftFront.getCurrentPosition());
            telemetry.addData("RF", rightFront.getCurrentPosition());
            telemetry.addData("LR", leftRear.getCurrentPosition());
            telemetry.addData("RR", rightRear.getCurrentPosition());
            telemetry.update();
        }

        stopDrive();
        setRunMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    private void resetEncoders() {
        setRunMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        setRunMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    private void setRunMode(DcMotor.RunMode mode) {
        leftFront.setMode(mode);
        rightFront.setMode(mode);
        leftRear.setMode(mode);
        rightRear.setMode(mode);
    }

    private void stopDrive() {
        leftFront.setPower(0);
        rightFront.setPower(0);
        leftRear.setPower(0);
        rightRear.setPower(0);
    }
}
