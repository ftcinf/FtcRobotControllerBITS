package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Hopper {
    private Follower follower;
    private final DcMotorEx HopperMotor;

    public Hopper(HardwareMap hardwareMap) {
        HopperMotor = hardwareMap.get(DcMotorEx.class, "Hopper");
    }

    public void on() {
        HopperMotor.setPower(1);
    }

    public void off() {
        HopperMotor.setPower(0);
    }
}