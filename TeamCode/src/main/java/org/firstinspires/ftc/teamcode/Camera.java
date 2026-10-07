package org.firstinspires.ftc.teamcode;
import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;

import java.util.List;

public class Camera {
    private Follower follower;
    private final Limelight3A LLCamera;

    public Camera(HardwareMap hardwareMap) {
        LLCamera = hardwareMap.get(Limelight3A.class, "limelight");
        LLCamera.setPollRateHz(100); // 100 Hz data rate
        LLCamera.start();
    }

    public void AprilTagInit() {
        LLCamera.pipelineSwitch(0);
        LLResult result = LLCamera.getLatestResult();
        while (result.getPipelineIndex() == 0) {
            result = LLCamera.getLatestResult();
        }


//
//    public void off() {
//        LLCamera.setVelocity(0);
//    }
    }
}