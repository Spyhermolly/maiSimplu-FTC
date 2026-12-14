package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "complex_sincron_opus")
public class complex_sincron_opus extends BaseAuto {

    @Override
    protected void onInit(){

        chooseAllianceColor();

        validStartingPoints.add(FieldPoint.START_OPUS1);
        validStartingPoints.add(FieldPoint.START_OPUS2);
        chooseStartingPose();

        chooseParkingPose();

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun(){

        // ne ducem la pozitia de scorare
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        // asteptam primul tip din partea aliatului
        sleep(4500);

        // tragem polenul nostru
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // luam polenul din floarea opusa
        intake.turnOn();
        extractor.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.FLOWER_OPUS.toTeamPose(isTeamRed).position, FieldPoint.FLOWER_OPUS.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        sleep(1000);
        intake.turnOff();

        // ne ducem inapoi in pozitia de tras
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        extractor.turnOff();

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // parcam la pozitia de parcare si lasam aliatul sa continue si tipul 3
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .splineTo(parkPoint.toTeamPose(isTeamRed).position, parkPoint.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
    }
}
