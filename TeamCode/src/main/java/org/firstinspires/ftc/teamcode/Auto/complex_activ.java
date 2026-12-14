package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "complex_activ")
public class complex_activ extends BaseAuto {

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

        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        // asteptam primul tip din partea aliatului
        sleep(4500);

        // tragem polenul nostru
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // luam polenul din floarea opusa
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.PREGATIRE_FLOWER_OPUS.toTeamPose(isTeamRed).position, FieldPoint.PREGATIRE_FLOWER_NORMAL.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        intake.turnOn();
        extractor.turnOn();

        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.FLOWER_OPUS.toTeamPose(isTeamRed).position, FieldPoint.FLOWER_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        sleep(1000);
        intake.turnOff();

        // ne ducem inapoi in pozitia de tras
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        extractor.turnOff();

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // luam polenul din floarea 2
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.PREGATIRE_FLOWER_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.PREGATIRE_FLOWER_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        extractor.turnOn();
        intake.turnOn();

        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.FLOWER_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.FLOWER_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        sleep(1000);
        intake.turnOff();

        // ne ducem sa scoram
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        extractor.turnOff();

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // luam polenul din gradina
        intake.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .turnTo(FieldPoint.GRADINA.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        intake.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.TERMINAT_GRADINA.toTeamPose(isTeamRed).position, FieldPoint.TERMINAT_GRADINA.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );
        sleep(1500);
        intake.turnOff();


        // ne ducem sa scoram
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // parcam la pozitia de parcare
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .splineTo(parkPoint.toTeamPose(isTeamRed).position, parkPoint.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );
    }
}
