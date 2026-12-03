package org.firstinspires.ftc.teamcode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;


public class Flywheel {
    private Follower follower;
    public final DcMotorEx Flywheelmotor;
    double SHOOTER_VELOCITY = -1600;
    double SHOOTER_MIN_VELOCITY = -1580;

    public Flywheel(HardwareMap hardwareMap) {
        Flywheelmotor = hardwareMap.get(DcMotorEx.class, "shooter");
        Flywheelmotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(300, 0, 0, 10));
    }

    public void on() {
        Flywheelmotor.setVelocity(SHOOTER_VELOCITY);
    }

    public void off() {
        Flywheelmotor.setVelocity(0);
    }
    public void setAndCheck() {
        Flywheelmotor.setVelocity(SHOOTER_VELOCITY - 10);
        while (SHOOTER_MIN_VELOCITY > Flywheelmotor.getVelocity() || Flywheelmotor.getVelocity() > SHOOTER_VELOCITY ) {
            Flywheelmotor.setVelocity(SHOOTER_VELOCITY - 10);
        }
    }

}