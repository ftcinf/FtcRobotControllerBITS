//package org.firstinspires.ftc.teamcode;
//
//
//import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;
//
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//
//
//@Disabled
//public class TDriveBase{
//    //varibles here ALL CAPS
//
//
//    public DcMotor motorFrontLeft = null;
//    public DcMotor motorFrontRight = null;
//    public DcMotor motorBackLeft = null;
//    public DcMotor motorBackRight = null;
//    public double leftFrontPower;
//    public double rightFrontPower;
//    public double leftBackPower;
//    public double rightBackPower;
//
//
//
//    void mecanumDrive(double forward, double strafe, double rotate) {
//
//        /* the denominator is the largest motor power (absolute value) or 1
//         * This ensures all the powers maintain the same ratio,
//         * but only if at least one is out of the range [-1, 1]
//         */
//        double denominator = Math.max(Math.abs(forward) + Math.abs(strafe) + Math.abs(rotate), 1);
//
//        leftFrontPower = (forward + strafe + rotate) / denominator;
//        rightFrontPower = (forward - strafe - rotate) / denominator;
//        leftBackPower = (forward - strafe + rotate) / denominator;
//        rightBackPower = (forward + strafe - rotate) / denominator;
//
//        motorFrontLeft.setPower(leftFrontPower);
//        motorFrontRight.setPower(rightFrontPower);
//        motorBackLeft.setPower(leftBackPower);
//        motorBackRight.setPower(rightBackPower);
//
//    }
//
//
//}
