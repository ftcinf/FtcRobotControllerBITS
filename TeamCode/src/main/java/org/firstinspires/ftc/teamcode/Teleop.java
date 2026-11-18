package org.firstinspires.ftc.teamcode;


import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;


import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="Teleop", group="Robot")

public class Teleop extends OpMode {

    // stop light
    public Servo stoplight = null;
    // camera stuff
    public Limelight3A camera = null;
    public double TX = 0;
    public double TY = 0;
    public double TA = 0;
    //varibles here ALL CAPS

    // hopper stuff
    public DcMotor hopper = null;
    // shooter stuff
    public DcMotorEx shooter = null;
     double SHOOTER_VELOCITY = -80;
    double SHOOTER_MIN_VELOCITY = -50;
    // intake stuff
    public DcMotor intake = null;
    // all motor stuff
    public DcMotor motorFrontLeft = null;
    public DcMotor motorFrontRight = null;
    public DcMotor motorBackLeft = null;
    public DcMotor motorBackRight = null;
    public double leftFrontPower;
    public double rightFrontPower;
    public double leftBackPower;
    public double rightBackPower;

   @Override
   public void init() {
       //initialize drive base

       motorFrontLeft = hardwareMap.get(DcMotor.class, "motorFrontLeft");
       motorFrontRight = hardwareMap.get(DcMotor.class, "motorFrontRight");
       motorBackLeft = hardwareMap.get(DcMotor.class, "motorBackLeft");
       motorBackRight = hardwareMap.get(DcMotor.class, "motorBackRight");
       intake = hardwareMap.get(DcMotor.class, "intake");
       shooter = hardwareMap.get(DcMotorEx.class, "shooter");
       hopper = hardwareMap.get(DcMotor.class, "hopper");
       stoplight = hardwareMap.get(Servo.class, "TrafficLight");
       camera = hardwareMap.get(Limelight3A.class, "limelight");
       motorFrontLeft.setDirection(DcMotor.Direction.FORWARD);
       motorBackLeft.setDirection(DcMotor.Direction.FORWARD);
       motorBackRight.setDirection(DcMotor.Direction.REVERSE);
       motorFrontRight.setDirection(DcMotor.Direction.REVERSE);

       motorFrontLeft.setZeroPowerBehavior(BRAKE);
       motorBackLeft.setZeroPowerBehavior(BRAKE);
       motorBackRight.setZeroPowerBehavior(BRAKE);
       motorFrontRight.setZeroPowerBehavior(BRAKE);
       // initialize camera

       aprilTagInit();
    }
    @Override
    public void loop() {


        //TDriveBase driveBase = new TDriveBase();
       mecanumDrive(-gamepad1.left_stick_y, -gamepad1.left_stick_x, gamepad1.right_stick_x);

        if(gamepad1.left_bumper){
             LineUp();
         }
        if (gamepad2.right_bumper){

            shoot();
        }
        else if (gamepad2.left_bumper){
            shooter.setVelocity(0);
        }

        if (gamepad2.b){
            hopper.setPower(1);
        }
        if (gamepad2.x){
            hopper.setPower(-1);
        }
        else {
            hopper.setPower(0);
        }

        if (gamepad1.left_trigger_pressed || gamepad2.left_trigger_pressed){
            intake.setPower(-1);
            hopper.setPower(1);
        }
        if (gamepad1.right_trigger_pressed || gamepad2.right_trigger_pressed){
            intake.setPower(1);
            hopper.setPower(-1);
        }
        else {
            intake.setPower(0);
            hopper.setPower(0);
        }

        if (gamepad2.x){
            stoplight.setPosition(1);
        }
        else{
            stoplight.setPosition(0);
        }


   }


    @Override
    public void stop() {
       //run code once after the driver hits stop
    }
    void mecanumDrive(double forward, double strafe, double rotate) {

        /* the denominator is the largest motor power (absolute value) or 1
         * This ensures all the powers maintain the same ratio,
         * but only if at least one is out of the range [-1, 1]
         */
        double denominator = Math.max(Math.abs(forward) + Math.abs(strafe) + Math.abs(rotate), 1);

        leftFrontPower = (forward + strafe + rotate) / denominator;
        rightFrontPower = (forward - strafe - rotate) / denominator;
        leftBackPower = (forward - strafe + rotate) / denominator;
        rightBackPower = (forward + strafe - rotate) / denominator;

        motorFrontLeft.setPower(leftFrontPower);
        motorFrontRight.setPower(rightFrontPower);
        motorBackLeft.setPower(leftBackPower);
        motorBackRight.setPower(rightBackPower);

    }
    public void aprilTagInit() {

        camera.setPollRateHz(100); // 100 Hz data rate
        camera.start();
        camera.pipelineSwitch(0);
        LLResult result = camera.getLatestResult();
        while (result.getPipelineIndex() == 0) {
            result = camera.getLatestResult();

        }
    }
    public void getAprilTagData() {
        LLResult result = camera.getLatestResult();
        TX = result.getTx();
        TY = result.getTy();
        TA = result.getTa();
    }

    public void LineUp() {
        if (TX > -0.01 && TX < .01) {
            shoot();
        } else if (TX < -0.01 || TX > 0.01) {
            // driveBase.mecanumDrive(0,0,TX);
        }
    }

    public void shoot(){
        shooter.setVelocity(SHOOTER_VELOCITY - 10);
        shooter.setVelocity(SHOOTER_VELOCITY - 10);
        while ((SHOOTER_MIN_VELOCITY > shooter.getVelocity() || shooter.getVelocity() > SHOOTER_VELOCITY) && gamepad1.right_bumper) {
            shooter.setVelocity(SHOOTER_VELOCITY - 10);
        }
        telemetry.addLine("shoot now");
    }
}