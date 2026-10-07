package org.firstinspires.ftc.teamcode;
import com.pedropathing.follower.Follower;


import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Intake {
    private Follower follower;
    private final DcMotorEx intakeMotor;

    public Intake(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intake");
    }

    public void on() {
        intakeMotor.setPower(1);
    }

    public void off() {
        intakeMotor.setPower(0);
    }
}