package org.firstinspires.ftc.teamcode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Flywheel {
    private Follower follower;
    public final DcMotorEx Flywheelmotor;
    double SHOOTER_VELOCITY = 1;
    double SHOOTER_MIN_VELOCITY = 0;

    public Flywheel(HardwareMap hardwareMap) {
        Flywheelmotor = hardwareMap.get(DcMotorEx.class, "Flywheel");
    }

    public void on() {
        Flywheelmotor.setVelocity(1);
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