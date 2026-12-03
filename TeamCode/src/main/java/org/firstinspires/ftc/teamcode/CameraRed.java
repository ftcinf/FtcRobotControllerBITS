package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes.FiducialResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.List;

public class CameraRed {
    public DcMotor motorFrontLeft = null;
    public DcMotor motorFrontRight = null;
    public DcMotor motorBackLeft = null;
    public DcMotor motorBackRight = null;
    public double leftFrontPower;
    public double rightFrontPower;
    public double leftBackPower;
    public double rightBackPower;
    private Follower follower;
    public final Limelight3A camera;
    public Flywheel flywheel;
    public TDriveBase driveBase;
    public boolean TARGET_FOUND = false;
    public double TX = 0;
    public double TY = 0;
    public double TA = 0;
//    public double ROLL = 0;
//    public double strafe = 0;
//    double headingError = 0;
//    public final double TURN_GAIN = 0.05;
//    public final double MAX_AUTO_TURN = 0.3;
    double ID = 0;
    String SIDE = "not Identified";
    public boolean TIPPED = false;
    double time =0;
    public CameraRed(HardwareMap hardwareMap) {
        motorFrontLeft = hardwareMap.get(DcMotor.class, "motorFrontLeft");
        motorFrontRight = hardwareMap.get(DcMotor.class, "motorFrontRight");
        motorBackLeft = hardwareMap.get(DcMotor.class, "motorBackLeft");
        motorBackRight = hardwareMap.get(DcMotor.class, "motorBackRight");
        camera = hardwareMap.get(Limelight3A.class, "limelight");
        camera.setPollRateHz(100); // 100 Hz data rate
        camera.pipelineSwitch(1);
        camera.start();
    }

//    public void AprilTagInit() {
//        LLResult result = LLCamera.getLatestResult();
//        while (result.getPipelineIndex() == 0) {
//            result = LLCamera.getLatestResult();
//        }
//        telemetry.addLine("Limelight is ready!");
//    }
    public void getAprilTagData() {
        LLResult result = camera.getLatestResult();
        if (result != null && result.isValid()) {
            TARGET_FOUND = true;
            TX = result.getTx();
            TY = result.getTy();
            TA = result.getTa();
            List<FiducialResult> fiducials = result.getFiducialResults();
            for (FiducialResult fiducial : fiducials) {
                ID = fiducial.getFiducialId();
                 }
            }
    }

//    public void LineUp() {
//        while (TX < -0.11 || TX > 0.11) {
//            strafe = 0;
//            headingError = 0;
//            TARGET_FOUND = false;
//            getAprilTagData();
//            if (TARGET_FOUND) {
//                if (TX > -0.11 && TX < .11) {
//                    flywheel.on();
//                    driveBase.off();
//                } else if (TX < -0.11 || TX > 0.11) {
//                    headingError = TX;
//                    strafe = Range.clip(headingError * TURN_GAIN, -MAX_AUTO_TURN, MAX_AUTO_TURN);
//                    moveRobot(strafe);
//                }
//            }
//        }
//    }
    public void tagIdentifier(){
        getAprilTagData();
        if (ID == 35 || ID == 36 ){
            SIDE = "red audience";
        }
        else if (ID == 31 || ID == 32 ){
            SIDE = "red scoring";
        }
        else if (ID == 39 || ID == 40 ){
            SIDE = "blue Audience";
        }
        else if (ID == 43 || ID == 44 ){
            SIDE = "blue scoring";
        }
        else {
            SIDE = "cannot identify";
        }
    }

    public void isItTipped(){
        getAprilTagData();
        if (TA < 1){
           TIPPED = true;
        }
        else {
          TIPPED = false;
        }
    }
    public void moveRobot(double bering) {

        double denominator = Math.max(Math.abs(bering), 1);

        leftFrontPower = (bering) / denominator;
        rightFrontPower = (-bering) / denominator;
        leftBackPower = (bering) / denominator;
        rightBackPower = (-bering) / denominator;

        motorFrontLeft.setPower(leftFrontPower * 1.5);
        motorFrontRight.setPower(rightFrontPower * 1.5);
        motorBackLeft.setPower(leftBackPower * 1.5);
        motorBackRight.setPower(rightBackPower * 1.5);

    }
    public boolean tipped(){
        time = time +  1;
        getAprilTagData();
        if (TA > 0){
            return true;
        }
        else if (time == 100 && TA ==0) {
            return false;
        }
        else {
            return false;
        }
    }
    public boolean didItGetHere(){
        return true;
    }
    public boolean didItGetHere2(){
        return true;
    }
    public boolean didItGetHere3(){
        return true;
    }
}