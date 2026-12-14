package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "park")
public class park extends BaseAuto {

    @Override
    protected void onInit(){

        chooseAllianceColor();

        validStartingPoints.add(FieldPoint.START_LANGA_PARCARE_STANGA);
        validStartingPoints.add(FieldPoint.START_LANGA_PARCARE_DREAPTA);
        chooseStartingPose();

        chooseParkingPose();

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun(){

        // doar parcam
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(parkPoint.toTeamPose(isTeamRed).position, parkPoint.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

    }
}
