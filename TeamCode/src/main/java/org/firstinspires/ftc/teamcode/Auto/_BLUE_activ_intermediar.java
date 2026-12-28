package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "_BLUE_activ_intermediar", group = "auto")
public class _BLUE_activ_intermediar extends BaseAuto {

    @Override
    protected void onInit(){

        isTeamRed = false;

        startPoint = FieldPoint.START_NORMAL2;
        parkPoint = FieldPoint.PARCARE_PARTEA_DREAPTA;

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun() {

        // primul tip
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        executeShootingCycle();

        // luam polenul din gradina
        extractGardenPollen();

        // ne ducem sa tragem polenul pe partea opusa a hiveului
        moveTo(FieldPoint.PREGATIRE_SCORARE_OPUS, normal_vel);
        moveTo(FieldPoint.SCORARE_OPUS, slow_vel);
        executeShootingCycle();

        // luam polenul din floarea opusa
        extractFlowerPollen(FieldPoint.FLOWER_OPUS);

        // ne ducem in pozitia de scorare opusa
        moveTo(FieldPoint.SCORARE_OPUS, slow_vel);
        rampa.turnOff();
        executeShootingCycle();

        // ne ducem sa luam si din floarea normala
        extractFlowerPollen(FieldPoint.FLOWER_NORMAL);

        // scoram in partea normala
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        rampa.turnOff();
        executeShootingCycle();

        // parcam
        park();
        stopAll();
    }
}
