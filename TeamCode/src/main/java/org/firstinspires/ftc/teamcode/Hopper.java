package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Hopper {
    private Follower follower;
    private final DcMotor HopperMotor;

    public Hopper(HardwareMap hardwareMap) {
        HopperMotor = hardwareMap.get(DcMotor.class, "hopper");
    }

    public void on() {
        HopperMotor.setPower(-.8);
    }

    public void off() {
        HopperMotor.setPower(0);
    }
}