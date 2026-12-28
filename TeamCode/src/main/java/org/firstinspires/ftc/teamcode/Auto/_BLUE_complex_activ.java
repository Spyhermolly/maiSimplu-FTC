package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "_BLUE_complex_activ", group = "auto")
public class _BLUE_complex_activ extends BaseAuto {

    @Override
    protected void onInit(){

        isTeamRed = false;

        startPoint = FieldPoint.START_OPUS2;
        parkPoint = FieldPoint.PARCARE_PARTEA_STANGA;

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun(){

        // ne ducem la pozitia de tragere si asteptam primul tip din partea aliatului
        moveTo(FieldPoint.SCORARE_OPUS, slow_vel);

        sleep(ALLIANCE_ROBOT_FIRST_TIP_DELAY);

        // tragem polenul nostru
        executeShootingCycle();

        // luam polenul din floarea opusa
        extractFlowerPollen(FieldPoint.FLOWER_OPUS);

        // ne ducem inapoi in pozitia de tras
        moveTo(FieldPoint.SCORARE_OPUS, slow_vel);
        rampa.turnOff();
        executeShootingCycle();

        // luam polenul din floarea 2
        extractFlowerPollen(FieldPoint.FLOWER_NORMAL);

        // ne ducem sa scoram
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        rampa.turnOff();
        executeShootingCycle();

        // luam polenul din gradina
        extractGardenPollen();

        // scoram
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        executeShootingCycle();

        park();
        stopAll();

    }
}
