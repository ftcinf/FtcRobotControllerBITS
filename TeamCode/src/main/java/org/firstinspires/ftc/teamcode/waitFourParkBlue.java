package org.firstinspires.ftc.teamcode; // make sure this aligns with class location
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;


import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous
public class waitFourParkBlue extends OpMode {
    private Follower follower;
    private Intake intake;
    private CameraBlue camera ;
    private Hopper hopper;
    private TrafficLight tl;
    private Flywheel flywheel;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    private final Pose start = poseFactory.of(80, 9, -90);
    private final Pose park1 = poseFactory.of(85.6731, 31.8109, -90);
    private final Pose park2 = poseFactory.of(124.1356, 26.0928, -90);//bottom
    //private final Pose park2 = poseFactory.of(123.7865, 43.7803, 0);//top

    // Path methods
    private Path startToPark1() {
        return Paths.line(start, park1).constant(park1);
    }
    public Path park1Topark2() {
        return Paths.line(park1, park2).constant(park2);
    }


    private Command autoRoutine() {
        return sequential(
                parallel(
                        infinite(camera :: getAprilTagData),
                        sequential(
                                instant(flywheel::setAndCheck),
                                instant(camera :: didItGetHere),
                                waitUntil(camera :: tipped),
                                waitMs(500),
                                instant(hopper :: on),
                                instant(camera :: didItGetHere2),
                                instant(tl :: on),
                                waitMs(3000),
                                instant(camera :: didItGetHere3),
                                follow(follower, startToPark1()),
                                follow(follower, park1Topark2()),
                                instant(flywheel::off),
                                instant(hopper::off),
                                instant(tl :: off),
                                instant(intake::off)
                        )
                )



        );
    }
    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake = new Intake(hardwareMap);
        camera = new CameraBlue(hardwareMap);
        hopper = new Hopper(hardwareMap);
        flywheel = new Flywheel(hardwareMap);
        tl = new TrafficLight(hardwareMap);
    }
    //@Override
    public void start() {
        schedule(autoRoutine());
    }
    //@Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        // add your other methods needed in the loop here

        telemetry.addData("can it see the april tag?", camera.TARGET_FOUND);
        telemetry.addData("what side?", camera.SIDE);
        telemetry.addData("TA", camera.TA);
        telemetry.addData("what is time?", camera.time);
        telemetry.addData("is it tipped?", camera.tipped());
        telemetry.addData("did it get here?", camera.didItGetHere());
        telemetry.addData("did it get here?", camera.didItGetHere2());
        telemetry.addData("did it get here?", camera.didItGetHere3());
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}
