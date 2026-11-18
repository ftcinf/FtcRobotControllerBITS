package org.firstinspires.ftc.teamcode; // make sure this aligns with class location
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
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.api.Paths.*;

@Autonomous
public class BlueAutoAudience extends OpMode {
    private Follower follower;
    private Intake intake;
    private Camera camera ;
    private Hopper hopper;
    private TrafficLight tl;
    private Flywheel flywheel;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    private final Pose start = poseFactory.of(80.0876, 8.7274, 90);
    private final Pose park = poseFactory.of(131.0555, 24.1308, 180);
    // Path methods
    private Path startToPark() {
        return line(start, park).linear(start,park);
    }


    private Command autoRoutine() {
        return sequential(
                instant(camera :: AprilTagInit),
                instant(flywheel::setAndCheck),
                instant(hopper::on),
                instant(camera :: getAprilTagData),
                //instant(camera :: LineUp),
                instant(tl :: on),
                follow(follower, startToPark())


        );
    }
    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake = new Intake(hardwareMap);
        camera = new Camera(hardwareMap);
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

        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}
