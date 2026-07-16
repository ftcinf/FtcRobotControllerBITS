package org.firstinspires.ftc.teamcode; // make sure this aligns with class location
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import static com.pedropathing.ivy.Scheduler.*;
import static com.pedropathing.ivy.pedro.PedroCommands.*;
import static com.pedropathing.ivy.groups.Groups.*;

@Autonomous(name = "testAuto", group = "Examples")
public class testAuto extends LinearOpMode {
    private Follower follower;
    private final Pose startPose = new Pose(72, 48, Math.toRadians(0)); // Start Pose of our robot. This is against the goal facing AWAY
    private final Pose endPose = new Pose(72, 80, Math.toRadians(90));
    private final Pose controlPoint1 = new Pose(113, 112);
    private final Pose controlPoint2 = new Pose(30, 112);
    private PathChain forward, back;

    public void buildPaths() {
        forward = follower.pathBuilder()
                .addPath(new BezierCurve(startPose,controlPoint1,endPose))
                .setLinearHeadingInterpolation(startPose.getHeading(), endPose.getHeading())
                .build();
        back = follower.pathBuilder()
                .addPath(new BezierCurve(endPose,controlPoint2,startPose))
                .setLinearHeadingInterpolation(endPose.getHeading(), startPose.getHeading())
                .build();
        /* This is our grabPickup1 PathChain. We are using a single path with a BezierLine, which is a straight line. */
    }

    public Command autoRoutine() {
        return sequential(
                /* Go To Score Command*/
                follow(follower, forward),
                /* Collect 3 Artifacts Command*/

                follow(follower, back, true)
        );

    }

    @Override
    public void runOpMode() {
        //These will run when the OpMode is initiated
        Scheduler.reset();
        follower = Constants.createFollower(hardwareMap);
        buildPaths();
        follower.setStartingPose(startPose);
        waitForStart();
        //We schedule all our commands when we start the OpMode
        schedule(autoRoutine());
        while (opModeIsActive()) {
            //Update the follower and execute the scheduler every loop
            follower.update();
            Scheduler.execute();
            // Feedback to Driver Hub for debugging
            telemetry.addData("x", follower.getPose().getX());
            telemetry.addData("y", follower.getPose().getY());
            telemetry.addData("heading", follower.getPose().getHeading());
            telemetry.update();
        }
    }

}