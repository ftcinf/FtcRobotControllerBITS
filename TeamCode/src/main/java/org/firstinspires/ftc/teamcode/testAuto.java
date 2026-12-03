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
import static com.pedropathing.ivy.groups.Groups.sequential;

@Autonomous
public class testAuto extends OpMode {
    private Follower follower;
    private Intake intake;
    private Hopper hopper;
    private Flywheel flywheel;
    private CameraBlue camera;
    private TDriveBase drivebase;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(71, 9, 90);
    private final Pose path1 = poseFactory.of(81, 22, 90);
    private final Pose point2 = poseFactory.of(71, 27, 90);
    private final Pose point2Control1 = poseFactory.of(88, 40, 0);
    private final Pose point3 = poseFactory.of(60, 22, 90);
    private final Pose point3Control1 = poseFactory.of(54, 40, 0);
    private final Pose point4 = poseFactory.of(71, 9, 90);

    public Path path1() {
        return Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3).constant(point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }


    private Command autoRoutine() {
        return sequential(
                instant(camera::isItTipped),
                instant(camera::tagIdentifier),
                //instant(camera::LineUp),
                instant(camera::getAprilTagData)

//                follow(follower, path1()),
//                follow(follower, path2()),
//                follow(follower, path3()),
//                follow(follower, path4()),
//                instant(intake::on),
//                instant(flywheel::on),
//                instant(hopper::on)
        );
    }

        @Override
        public void init () {
            Scheduler.reset();
            follower = Constants.create(hardwareMap);
            follower.setPose(start);
            follower.update();
            intake = new Intake(hardwareMap);
            hopper = new Hopper(hardwareMap);
            flywheel = new Flywheel(hardwareMap);
            camera = new CameraBlue(hardwareMap);
            drivebase = new TDriveBase(hardwareMap);
        }
        //@Override
        public void start () {
            schedule(autoRoutine());
        }
        //@Override
        public void loop () {
            follower.update();
            Scheduler.execute();
            // add your other methods needed in the loop here
            telemetry.addData("can it see the april tag?", camera.TARGET_FOUND);
            telemetry.addData("what side?", camera.SIDE);
            telemetry.addData("is it tipped?", camera.TIPPED);
            telemetry.addData("TX", camera.TX);
            telemetry.addData("Follower Mode", follower.mode());

            telemetry.update();
        }
    }

