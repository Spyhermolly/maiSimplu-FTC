package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "_BLUE_complex_sincron_opus", group = "auto")
public class _BLUE_complex_sincron_opus extends BaseAuto {

    @Override
    protected void onInit(){

        isTeamRed = false;

        startPoint = FieldPoint.START_OPUS2;
        parkPoint = FieldPoint.PARCARE_PARTEA_STANGA;

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun(){

        // ne ducem la pozitia de scorare
        moveTo(FieldPoint.SCORARE_OPUS, slow_vel);

        // asteptam primul tip din partea aliatului
        sleep(4500);

        // tragem polenul nostru
        executeShootingCycle();

        // luam polenul din floarea opusa
        extractFlowerPollen(FieldPoint.FLOWER_OPUS);

        // ne ducem inapoi in pozitia de tras
        moveTo(FieldPoint.SCORARE_OPUS, slow_vel);
        executeShootingCycle();

        // parcam la pozitia de parcare si lasam aliatul sa continue si tipul 3
        park();
    }
}
