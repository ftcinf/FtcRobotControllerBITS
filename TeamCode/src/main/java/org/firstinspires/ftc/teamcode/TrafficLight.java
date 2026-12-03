package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


public class TrafficLight {
    private Follower follower;
    private final Servo TrafficLight;

    public TrafficLight(HardwareMap hardwareMap) {
        TrafficLight = hardwareMap.get(Servo.class, "TrafficLight");
    }

    public void on() {
        TrafficLight.setPosition(0);
    }

    public void off() {
        TrafficLight.setPosition(1);
    }
}
