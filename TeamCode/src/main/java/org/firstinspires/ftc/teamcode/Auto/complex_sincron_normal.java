package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "complex_sincron_normal", group = "auto")
public class complex_sincron_normal extends BaseAuto {

    @Override
    protected void onInit(){

        chooseAllianceColor();

        validStartingPoints.add(FieldPoint.START_NORMAL1);
        validStartingPoints.add(FieldPoint.START_NORMAL2);
        chooseStartingPose();

        chooseParkingPose();

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun(){

        // primul tip
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        executeShootingCycle();

        // luam polenul din primul flower
        extractFlowerPollen(FieldPoint.FLOWER_NORMAL);

        // ne ducem la pozitia de tras
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        rampa.turnOff();

        // asteptam estimativ cand credem ca e gata aliatul cu tipul opus
        sleep(12000);

        // scoram
        executeShootingCycle();

        // luam polenul din gradina
        extractGardenPollen();

        // scoram din nou
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        executeShootingCycle();

        // parcam la pozitia de parcare
        park();
        stopAll();

    }
}
