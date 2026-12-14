package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "activ_intermediar")
public class activ_intermediar extends BaseAuto {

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

        // luam polenul din gradina
        intake.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.GRADINA.toTeamPose(isTeamRed).position, FieldPoint.GRADINA.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        sleep(500);
        intake.turnOff();

        // ne ducem sa tragem polenul pe partea opusa a hiveului
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        // folosim shooterul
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

        // ne ducem in pozitia de scorare opusa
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

        // luam restul de polen de la prima floare
        intake.turnOn();
        extractor.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.FLOWER_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.FLOWER_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
        sleep(1000);

        // ne ducem la prima pozitie de scorare
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        intake.turnOff();
        extractor.turnOff();

        // folosim shooterul
        shooter.spinUp();
        sleep(1500);
        shooter.stop_shooter();

        // parcam la pozitia de parcare, in timp logaritmic :)))
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .splineTo(parkPoint.toTeamPose(isTeamRed).position, parkPoint.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
    }
}
