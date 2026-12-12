package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "auto_test")
public class autoTest extends BaseAuto {

    private PinpointDrive drive;

    @Override
    protected void onInit() {
        drive = new PinpointDrive(hardwareMap, new Pose2d(-40, -64, Math.toRadians(90)) , true);
    }



    @Override
    protected void onRun() {


        Actions.runBlocking(
                drive.actionBuilder(new Pose2d(drive.pose.position.x, drive.pose.position.y, drive.pose.heading.toDouble()))

                        .splineTo(new Vector2d(0, -36), Math.toRadians(0))

                        //.strafeToLinearHeading(new Vector2d(-40,40), Math.toRadians(90))
                        //.strafeToLinearHeading(new Vector2d(0,40), Math.toRadians(90))
                        //.strafeToLinearHeading(new Vector2d(0,-36), Math.toRadians(90))
                        //.strafeToLinearHeading(new Vector2d(-56,-24), Math.toRadians(90))

                        .build()
        );
        sleep(30000);
    }
}