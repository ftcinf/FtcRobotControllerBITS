package org.firstinspires.ftc.teamcode;
import static java.lang.Thread.sleep;

import com.pedropathing.follower.Follower;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Intake {
    private Follower follower;
    private final DcMotor intakeMotor;

    public Intake(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
    }

    public void on() {
        intakeMotor.setPower(-1);
    }

    public void off() {
        intakeMotor.setPower(0);
    }


//    public void pause() {
//       sleep(1000);
//    }
}