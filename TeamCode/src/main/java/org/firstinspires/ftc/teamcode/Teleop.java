package org.firstinspires.ftc.teamcode;


import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;


import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name="Teleop", group="Robot")

public class Teleop extends OpMode {

    // stop light
    public Servo stoplight = null;
    // camera stuff
    boolean TARGET_FOUND = false;
    public Limelight3A camera = null;
    public double TX = 0;
    public double TY = 0;
    public double TA = 0;
    public double ID =0;
    //varibles here ALL CAPS

    // hopper stuff
    public DcMotor hopper = null;
    // shooter stuff
    public DcMotorEx shooter = null;
     double SHOOTER_VELOCITY = -1600;
    double SHOOTER_MIN_VELOCITY = -1580;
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
    public final double TURN_GAIN = 0.05;   //  Turn Control "Gain".  e.g. Ramp up to 25% power at a 25 degree error. (0.25 / 25.0)
    public final double MAX_AUTO_TURN = 0.3;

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
       motorFrontLeft.setDirection(DcMotor.Direction.REVERSE);
       motorBackLeft.setDirection(DcMotor.Direction.REVERSE);
       motorBackRight.setDirection(DcMotor.Direction.FORWARD);
       motorFrontRight.setDirection(DcMotor.Direction.FORWARD);
       telemetry.addLine("after hardwearmap");
       motorFrontLeft.setZeroPowerBehavior(BRAKE);
       motorBackLeft.setZeroPowerBehavior(BRAKE);
       motorBackRight.setZeroPowerBehavior(BRAKE);
       motorFrontRight.setZeroPowerBehavior(BRAKE);
       telemetry.addLine("motors initialized");

       shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(300, 0, 0, 10));
       telemetry.addLine("init compleated");
       telemetry.update();
       // initialize camera

       camera.setPollRateHz(100); // 100 Hz data rate
       telemetry.addLine("poll rate compleated");
       camera.pipelineSwitch(2);
       telemetry.addLine("pipeline compleated");
       camera.start();
       telemetry.addLine("camera init compleated");
       telemetry.update();
    }
    @Override
    public void loop() {


        //TDriveBase driveBase = new TDriveBase();

       mecanumDrive(-gamepad1.left_stick_y, -gamepad1.left_stick_x, gamepad1.right_stick_x);
        double strafe = 0;
        double headingError = 0;
        double forward = 0;
        double forwardError = 0;
        TARGET_FOUND = false;
        getAprilTagData();
        if(gamepad2.b && TARGET_FOUND){
            telemetry.addLine("left bumper g1");
            telemetry.update();
             if (TX > -0.11 && TX < .11) {
                shoot();
                motorFrontLeft.setPower(0);
                motorFrontRight.setPower(0);
                motorBackLeft.setPower(0);
                motorBackRight.setPower(0);
           }else if (TX < -0.11 || TX > 0.11) {
                 shoot();
                 headingError = TX;
                 forwardError = TA;
                 strafe = Range.clip(headingError * TURN_GAIN, -MAX_AUTO_TURN, MAX_AUTO_TURN);
                 forward = Range.clip(forwardError * TURN_GAIN, -MAX_AUTO_TURN, MAX_AUTO_TURN);
                 moveRobot(strafe,forward);
            }
         }
        if (gamepad2.right_bumper){
            telemetry.addLine("right bumper");
            telemetry.update();
            shoot();
        }
        else if (gamepad2.left_bumper){
            shooter.setVelocity(0);
            telemetry.addLine("left bumper g2");

        }

//        if (gamepad2.b){
//            hopper.setPower(1);
//            telemetry.addLine("b");
//            telemetry.update();
//        }
//        if (gamepad2.x){
//            hopper.setPower(-1);
//            telemetry.addLine("x g2");
//            telemetry.update();
//        }
//        else {
//            hopper.setPower(0);
//        }
        getAprilTagData();
        if (TA > .3){

            gamepad1.rumble(1,2,1000);
        }
        else if (TA <.3){
            gamepad1.rumble(0,0,0);
        }


        if (gamepad1.left_trigger_pressed || gamepad2.left_trigger_pressed){
            telemetry.addLine("intake");
            intake.setPower(-1);
            hopper.setPower(1);
        }
        if (gamepad1.right_trigger_pressed || gamepad2.right_trigger_pressed){
            telemetry.addLine("intake2");
            intake.setPower(1);
            hopper.setPower(-.8);
        }
        else {
            intake.setPower(0);
            hopper.setPower(0);
        }

        if (gamepad2.x){
            telemetry.addLine("x");
            stoplight.setPosition(0);

        }
        else{
            stoplight.setPosition(1);
        }
     telemetry.addData("TX",TX);
     telemetry.addData("TA",TA);
     telemetry.addData("TY",TY);
     telemetry.update();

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



    public void getAprilTagData() {
        LLResult result = camera.getLatestResult();
            if (result != null && result.isValid()) {

                TARGET_FOUND = true;
                TX = result.getTx();
                TY = result.getTy();
                TA = result.getTa();
        }
    }

    public void shoot(){
        shooter.setVelocity(SHOOTER_VELOCITY - 10);
        shooter.setVelocity(SHOOTER_VELOCITY - 10);
        while ((SHOOTER_MIN_VELOCITY > shooter.getVelocity() || shooter.getVelocity() > SHOOTER_VELOCITY) && gamepad2.right_bumper) {
            shooter.setVelocity(SHOOTER_VELOCITY - 10);

        }
        telemetry.addLine("shoot now");
        gamepad2.rumble(1,2,1000);
    }
         public void moveRobot(double bering,double backup) {

                double denominator = Math.max(Math.abs(bering+backup), 1);

                shooter.setVelocity(0);
                intake.setPower(0);
                shoot();

                leftFrontPower = (bering) / denominator;
                rightFrontPower = (-bering) / denominator;
                leftBackPower = (bering) / denominator;
                rightBackPower = (-bering) / denominator;

                motorFrontLeft.setPower(leftFrontPower * 1.5);
                motorFrontRight.setPower(rightFrontPower * 1.5);
                motorBackLeft.setPower(leftBackPower * 1.5);
                motorBackRight.setPower(rightBackPower * 1.5);


                telemetry.addData("front left power", leftFrontPower);
                telemetry.addData("front right power", -rightFrontPower);
                telemetry.addData("back left power", -leftBackPower);
                telemetry.addData("back right power", rightBackPower);
                telemetry.update();
            }









}