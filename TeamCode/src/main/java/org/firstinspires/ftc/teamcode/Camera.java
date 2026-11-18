package org.firstinspires.ftc.teamcode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;

import org.firstinspires.ftc.teamcode.Teleop;
import java.util.List;

public class Camera {
    private Follower follower;
    private final Limelight3A LLCamera;
   // TFlywheel flywheel = new TFlywheel();
    //TDriveBase driveBase = new TDriveBase();
    Teleop teleop = new Teleop();

    public double TX = 0;
    public double TY = 0;
    public double TA = 0;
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
        telemetry.addLine("Limelight is ready!");
    }
    public void getAprilTagData() {
        LLResult result = LLCamera.getLatestResult();
        TX = result.getTx();
        TY = result.getTy();
        TA = result.getTa();
    }
//    public void LineUp() {
//        if (TX > -0.01 && TX < .01) {
//            flywheel.on();
//        } else if (TX < -0.01 || TX > 0.01) {
//            //driveBase.mecanumDrive(0,0,TX);
//        }
//    }
}