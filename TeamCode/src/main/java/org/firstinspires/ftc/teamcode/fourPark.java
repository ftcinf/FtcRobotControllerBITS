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
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous
public class fourPark extends OpMode {
    private Follower follower;
    private Intake intake;
    private Camera camera;
    private Hopper hopper;
    private Flywheel flywheel;
    private TrafficLight tl;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    private final Pose start = poseFactory.of(85.8, 132.6, 90);
    private final Pose intaking = poseFactory.of(80.9021, 70.6768, 90);
    private final Pose park1 = poseFactory.of(81.6443, 30.3359, 90);

    private final Pose park2 = poseFactory.of(126.1048, 24.2158, 90);//bottom
    //private final Pose park2 = poseFactory.of(123.312, 44.696, -180);//top

    // Path methods
    private Path startToIntaking() {
        return Paths.line(start, intaking).constant(intaking);
    }
    public Path intakingtopark1() {
        return Paths.line(intaking, park1).constant(park1);
    }

    public Path park1topark2() {
        return Paths.line(park1, park2).constant(park2);
    }

    private Command autoRoutine() {
        return sequential(
                instant(camera :: getAprilTagData),
                instant(flywheel::setAndCheck),
                instant(hopper :: on),
                instant(tl :: on),
                waitMs(3000),
                follow(follower, startToIntaking()),
                follow(follower, intakingtopark1()),
                follow(follower,park1topark2()),
                instant(flywheel::off),
                instant(hopper::off),
                instant(tl :: off)
        );
    }
    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake = new Intake(hardwareMap);
        hopper = new Hopper(hardwareMap);
        flywheel = new Flywheel(hardwareMap);
        camera = new Camera(hardwareMap);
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

        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}
