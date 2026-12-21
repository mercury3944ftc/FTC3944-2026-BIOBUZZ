package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Shooter {

    private final DcMotorEx shooter;
    private boolean isRunning;
    private double targetRPM;

    public Shooter(DcMotorEx shooter1) {
        this.shooter = shooter1;
    }

    public void shoot(double rpm) {
        shooter.setVelocity(rpm);
        isRunning = true;
        targetRPM = rpm;
    }

    public void stopShooting() {
        shooter.setPower(0);
        isRunning = false;
    }

    public String getCoeff() {
        PIDFCoefficients coeff = shooter.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
        return coeff.p + ", " + coeff.i + ", " + coeff.d;
    }

    public double getRPM() {
        return shooter.getVelocity();
    }

    @SuppressWarnings("unused")
    public boolean running() {
        return isRunning;
    }

    public boolean isAtSpeed()
    {
        return isRunning && Math.abs(shooter.getVelocity() - targetRPM) < 100;
    }
}
