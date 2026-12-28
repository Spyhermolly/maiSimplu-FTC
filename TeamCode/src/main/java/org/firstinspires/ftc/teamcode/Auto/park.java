package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "park", group = "auto")
public class park extends BaseAuto {

    @Override
    protected void onInit(){

        chooseAllianceColor();

        validStartingPoints.add(FieldPoint.START_LANGA_PARCARE_STANGA);
        validStartingPoints.add(FieldPoint.START_LANGA_PARCARE_DREAPTA);
        chooseStartingPose();

        chooseParkingPose();

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);
        rampa.turnOff();

    }

    @Override
    protected void onRun(){

        // doar parcam
        park();
        stopAll();

    }
}
