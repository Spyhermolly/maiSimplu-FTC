package org.firstinspires.ftc.teamcode.Auto;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.PinpointDrive;
import org.firstinspires.ftc.teamcode.systems.Extractor;
import org.firstinspires.ftc.teamcode.systems.Intake;
import org.firstinspires.ftc.teamcode.systems.Shooter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public abstract class BaseAuto extends LinearOpMode {

    protected PinpointDrive drive;
    protected Intake intake;
    protected Extractor extractor;
    protected Shooter shooter;

    protected boolean isTeamRed = true; // var care decide unde pe teren ne situam, in simetric fata de ce echipa; Normalul e rosu

    protected List<FieldPoint> validStartingPoints = new ArrayList<>();

    FieldPoint startPoint = FieldPoint.START_NORMAL1; // selected starting point
    FieldPoint parkPoint = FieldPoint.PARCARE_CENTRU; // selected park point

    protected VelConstraint slow_vel = new MinVelConstraint(Arrays.asList(
            new TranslationalVelConstraint(25),
            new AngularVelConstraint(Math.PI)
    ));

    @Override
    public final void runOpMode() {
        intake = new Intake(hardwareMap);
        extractor = new Extractor(hardwareMap);
        shooter = new Shooter(hardwareMap);

        onInit();

        waitForStart();
        if (isStopRequested()) return;

        onRun();
    }

    protected void onInit() {
        // Se da overide dupa caz
    }

    protected abstract void onRun();

    // -------- CONTEXTUL DINAINTEA MECIULUI IN AUTONOMIE ----------
    protected void chooseAllianceColor(){

        while(!opModeIsActive() && !isStopRequested()){
            if(gamepad1.circle){
                // rosu
                isTeamRed = true;
                break;
            }
            if(gamepad1.square){
                // albastru
                isTeamRed = false;
                break;
            }

            telemetry.addLine("Selecteaza culoarea echipei:");
            telemetry.addLine("ROSU     - Circle");
            telemetry.addLine("ALBASTRU - Square");
            telemetry.update();

            sleep(50);
        }

        telemetry.addData("Echipa selectata: ", isTeamRed ? "ROSU" : "ALBASTRU");
        telemetry.update();

        if(!isStopRequested() && !opModeIsActive()) sleep(1000);

    }

    protected void chooseStartingPose(){

        if(validStartingPoints.isEmpty()){
            startPoint = FieldPoint.START_NORMAL1;
            drive.pose = startPoint.toTeamPose(isTeamRed);
            return;
        }

        if(validStartingPoints.size() == 1){
            startPoint = validStartingPoints.get(0);
            drive.pose = startPoint.toTeamPose(isTeamRed);
            return;
        }

        int index = 0;
        while(!opModeIsActive() && !isStopRequested()){

            if (gamepad1.triangle && validStartingPoints.size() >=1) {index = 0; break;}
            if (gamepad1.circle   && validStartingPoints.size() >=2) {index = 1; break;}
            if (gamepad1.cross    && validStartingPoints.size() >=3) {index = 2; break;}
            if (gamepad1.square   && validStartingPoints.size() >=4) {index = 3; break;}


            telemetry.addLine("Selecteaza pozitia de start:");

            for(int i = 0; i<validStartingPoints.size(); i++){
                FieldPoint pt = validStartingPoints.get(i);
                Pose2d teamPose = pt.toTeamPose(isTeamRed);
                String buton = "";
                switch (i){
                    case 0:
                        buton = "TRIANGLE";
                        break;
                    case 1:
                        buton = "CIRCLE  ";
                        break;
                    case 2:
                        buton = "CROSS   ";
                        break;
                    case 3 :
                        buton = "SQUARE  ";
                }

                telemetry.addData("[" + buton + "] Pozitia " + (i+1) + ": ", pt.name());
                telemetry.addData("X, Y, Heading: ", teamPose.position.x + ", " + teamPose.position.y + ", " + Math.toDegrees(teamPose.heading.toDouble()));
                telemetry.addData("", ""); // newline
            }
            telemetry.update();
            sleep(50);

        }

        startPoint = validStartingPoints.get(index);

        telemetry.addData("Pozitia de start selectata: ", startPoint.name());
        telemetry.update();

        if(!isStopRequested() && !opModeIsActive()) sleep(1000);

    }

    protected void chooseParkingPose(){
        while(!opModeIsActive() && !isStopRequested()){
            if(gamepad1.square){
                parkPoint = FieldPoint.PARCARE_PARTEA_STANGA;
                break;
            }
            if(gamepad1.triangle){
                parkPoint = FieldPoint.PARCARE_CENTRU;
                break;
            }
            if(gamepad1.circle){
                parkPoint = FieldPoint.PARCARE_PARTEA_DREAPTA;
                break;
            }

            telemetry.addLine("Selecteaza pozitia de parcare:");
            telemetry.addLine("PARCARE STANGA - Square");
            telemetry.addLine("PARCARE CENTRU - Triangle");
            telemetry.addLine("PARCARE DREAPTA - Circle");
            telemetry.update();

            sleep(50);
        }

        telemetry.addData("Pozitia de parcare selectata: ", parkPoint.name());
        telemetry.update();

        if(!isStopRequested() && !opModeIsActive()) sleep(1000);

    }



}