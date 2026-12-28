package org.firstinspires.ftc.teamcode.Auto;

import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

import java.util.Arrays;

@Autonomous(name = "activ_simplu", group = "auto")
public class activ_simplu extends BaseAuto {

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

        park();
        stopAll();
    }
}
