package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;

public class IntakeFeeder {

    private final DcMotor intake1;
    private final DcMotor feeder;

    private final double power = 1.0;

    public IntakeFeeder(DcMotor intake1, DcMotor feeder) {
        this.intake1 = intake1;
        this.feeder = feeder;
    }


    public void runIntake1() {
        intake1.setPower(power);
    }

    public void runFeeder() {
        feeder.setPower(-power);
    }

    public void reverse() {
        feeder.setPower(power * 0.5);
        intake1.setPower(-power * 0.5);
    }

    public void stopIntake1() {
        intake1.setPower(0);
    }

    public void stopFeeder() {
        feeder.setPower(0);
    }
}
