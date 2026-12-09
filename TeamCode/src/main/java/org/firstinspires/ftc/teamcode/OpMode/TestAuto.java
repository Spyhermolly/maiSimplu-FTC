package org.firstinspires.ftc.teamcode.OpMode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "TestAuto")
public class TestAuto extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException{

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        Pose2d startPose = new Pose2d(-115.0, -61.0, Math.toRadians(0.0));
        PinpointDrive drive = new PinpointDrive(hardwareMap, startPose, false);

        Action traseu = drive.actionBuilder(startPose)
                .turnTo(Math.toRadians(15.00))
                .build();

        waitForStart();

        if(isStopRequested()) return;

        Actions.runBlocking(traseu);

    }
}
