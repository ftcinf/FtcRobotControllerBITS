//package org.firstinspires.ftc.teamcode;
//
//
//import com.pedropathing.follower.Follower;
//import com.qualcomm.hardware.limelightvision.LLResult;
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.robotcore.hardware.Servo;
//
//public class TCamera {
//    TFlywheel flywheel = new TFlywheel();
//    //TDriveBase driveBase = new TDriveBase();
//
//    private Follower follower;
//    public Limelight3A camera;
//    public double TX = 0;
//    public double TY = 0;
//    public double TA = 0;
//
////    public void aprilTagInit() {
////
////        camera.setPollRateHz(100); // 100 Hz data rate
////        camera.start();
////        camera.pipelineSwitch(0);
////        LLResult result = camera.getLatestResult();
////        while (result.getPipelineIndex() == 0) {
////            result = camera.getLatestResult();
////
////        }
////    }
//
//    public void getAprilTagData() {
//        LLResult result = camera.getLatestResult();
//        TX = result.getTx();
//        TY = result.getTy();
//        TA = result.getTa();
//    }
//
//    public void LineUp() {
//        if (TX > -0.01 && TX < .01) {
//            flywheel.on();
//        } else if (TX < -0.01 || TX > 0.01) {
//           // driveBase.mecanumDrive(0,0,TX);
//        }
//    }
//}