package org.firstinspires.ftc.teamcode;


import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;


public class intake {
    private final DcMotorEx i;
    public static double off = 0;
    public static double idle = 0.5;
    public static double in = 1;
    public static double out = -1;


    public intake(HardwareMap hardwareMap) {
        i = hardwareMap.get(DcMotorEx.class, "intake");
        set(0);
    }

    public void set(double power) {
        i.setPower(power);
    }

    public Command spinIn() {
        set(in);

    }

    public void spinOut() {
        set(out);
    }

    public void spinOff() {
        set(off);
    }

    public void spinIdle() {
        set(idle);
    }

    public CommandBuilder off() {
        return Commands.instant(() -> set(off));
    }

    public CommandBuilder in() {
        return Commands.instant(() -> set(in));
    }

    public CommandBuilder out() {
        return Commands.instant(() -> set(out));
    }

    public CommandBuilder idle() {
        return Commands.instant(this::spinIdle);
    }

    public CommandBuilder toggleIn() {
        return Commands.instant(() -> {
            if (i.getPower() != 0)
                spinOff();
            else
                spinIn();
        });
    }

    public CommandBuilder toggleOut() {
        return Commands.instant(() -> {
            if (i.getPower() != 0)
                spinOff();
            else
                spinOut();
        });
    }

    public String getCurrent() {
        return "Intake Motor: " + i.getCurrent(CurrentUnit.AMPS);
    }
}