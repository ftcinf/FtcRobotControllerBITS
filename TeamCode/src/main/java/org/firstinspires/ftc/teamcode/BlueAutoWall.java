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
public class BlueAutoWall extends OpMode {
    private Follower follower;
    private Intake intake;
    private Camera camera;
    private Hopper hopper;
    private Flywheel flywheel;
    private TrafficLight tl;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    private final Pose start = poseFactory.of(82.9967, 132.3943, -90);
    private final Pose intake1 = poseFactory.of(126.838, 120.2052, 69);
    private final Pose intaking = poseFactory.of(133.2381, 133.9363, 65.0097);
    // Path methods
    private Path startToIntake1() {
        return line(start, intake1).linear(start, intake1);
    }
    private Path intake1ToIntaking(){
        return line(intake1, intaking).tangent();
    }
    private Command autoRoutine() {
        return sequential(
                instant(camera :: AprilTagInit),
                instant(camera :: getAprilTagData),
                instant(flywheel::setAndCheck),
                instant(hopper::on),
                //instant(camera :: LineUp),
                instant(tl :: on),
                follow(follower, startToIntake1()),
                instant(intake::on),
                follow(follower, intake1ToIntaking())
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
