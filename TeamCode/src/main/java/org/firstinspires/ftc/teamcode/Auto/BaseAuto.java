package org.firstinspires.ftc.teamcode.Auto;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.PinpointDrive;

public abstract class BaseAuto extends LinearOpMode {

    protected PinpointDrive drive;

    @Override
    public final void runOpMode() {
        drive   = new PinpointDrive(hardwareMap, new Pose2d(new Vector2d(0.0, 0.0), Math.toRadians(0)) , true);
        onInit();

        waitForStart();
        if (isStopRequested()) return;

        onRun();
    }

    protected void onInit() {

    }

    protected abstract void onRun();

}