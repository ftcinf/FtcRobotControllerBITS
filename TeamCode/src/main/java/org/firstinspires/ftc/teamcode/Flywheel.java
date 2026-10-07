package org.firstinspires.ftc.teamcode;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Flywheel {
    private Follower follower;
    private final DcMotorEx Flywheelmotor;

    public Flywheel(HardwareMap hardwareMap) {
        Flywheelmotor = hardwareMap.get(DcMotorEx.class, "Flywheel");
    }

    public void on() {
        Flywheelmotor.setVelocity(1);
    }

    public void off() {
        Flywheelmotor.setVelocity(0);
    }
}