package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "complex_sincron_normal")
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
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        // ne ducem la pozitia de tras
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // luam polenul din primul flower
        extractor.turnOn();
        intake.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .splineTo(FieldPoint.FLOWER_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.FLOWER_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        sleep(1000);
        intake.turnOff();

        // ne ducem la pozitia de tras
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        extractor.turnOff();

        // asteptam estimativ cand credem ca e gata aliatul cu tipul opus
        sleep(12000);

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // luam polenul din gradina
        intake.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.GRADINA.toTeamPose(isTeamRed).position, FieldPoint.GRADINA.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        sleep(500);
        intake.turnOff();

        // ne ducem inapoi la pozitia de scorare
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // parcam la pozitia de parcare
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .splineTo(parkPoint.toTeamPose(isTeamRed).position, parkPoint.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
    }
}
