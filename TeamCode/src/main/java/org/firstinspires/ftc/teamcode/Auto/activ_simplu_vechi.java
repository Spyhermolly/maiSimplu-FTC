package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "activ_simplu_vechi")
public class activ_simplu_vechi extends BaseAuto {

    @Override
    protected void onInit(){
        chooseAllianceColor();

        validStartingPoints.add(FieldPoint.START_NORMAL1);
        validStartingPoints.add(FieldPoint.START_NORMAL2);
        chooseStartingPose();

        chooseParkingPose();

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);
        rampa.turnOff();

    }

    @Override
    protected void onRun(){

        // primul tip
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        // ne ducem la pozitia de tras
                        .strafeToLinearHeading(FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_NORMAL.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );
        // folosim shooterul
        ///shooter.spinUp();
        intake.turnReverse();
        sleep(1500);
        intake.turnOff();
        ///shooter.stop_shooter();

        // luam polenul din gradina
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .turnTo(FieldPoint.GRADINA.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );

        intake.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        //.strafeToLinearHeading(FieldPoint.GRADINA.toTeamPose(isTeamRed).position, FieldPoint.GRADINA.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .strafeToLinearHeading(FieldPoint.TERMINAT_GRADINA.toTeamPose(isTeamRed).position, FieldPoint.TERMINAT_GRADINA.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );
        sleep(1500);
        intake.turnOff();

        // ne ducem sa tragem polenul pe partea opusa a hiveului
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        // folosim shooterul
        ///shooter.spinUp();
        intake.turnReverse();
        sleep(1500);
        intake.turnOff();
        ///shooter.stop_shooter();

        // luam polenul din floarea opusa
        intake.turnOn();
        rampa.turnOn();
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.PREGATIRE_FLOWER_OPUS.toTeamPose(isTeamRed).position, FieldPoint.PREGATIRE_FLOWER_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .strafeToLinearHeading(FieldPoint.FLOWER_OPUS.toTeamPose(isTeamRed).position, FieldPoint.FLOWER_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );
        sleep(1000);
        intake.turnOff();

        // ne ducem in pozitia de scorare opusa
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).position, FieldPoint.SCORARE_OPUS.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        rampa.turnOff();
        // folosim shooterul
        ///shooter.spinUp();
        intake.turnReverse();
        sleep(1500);
        intake.turnOff();
        ///shooter.stop_shooter();

        // parcam la pozitia de parcare
        Actions.runBlocking(
                drive.actionBuilder(drive.pose)
                        .splineTo(parkPoint.toTeamPose(isTeamRed).position, parkPoint.toTeamPose(isTeamRed).heading.toDouble(), slow_vel)
                        .build()
        );

        // Oprire
        rampa.turnOff();
        shooter.turnTransferOff();
        shooter.stop_shooter();
        intake.turnOff();
        drive.setDrivePowers(new PoseVelocity2d(new Vector2d(0.0, 0.0), 0.0));

    }
}
