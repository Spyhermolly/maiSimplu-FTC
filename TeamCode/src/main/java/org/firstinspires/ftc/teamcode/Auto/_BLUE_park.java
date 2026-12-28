package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "_BLUE_park", group = "auto")
public class _BLUE_park extends BaseAuto {

    @Override
    protected void onInit(){

        isTeamRed = false;

        startPoint = FieldPoint.START_LANGA_PARCARE_STANGA;
        parkPoint = FieldPoint.PARCARE_PARTEA_STANGA;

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
