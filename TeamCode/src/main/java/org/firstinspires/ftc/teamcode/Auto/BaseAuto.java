package org.firstinspires.ftc.teamcode.Auto;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.VelConstraint;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.PinpointDrive;
import org.firstinspires.ftc.teamcode.systems.Intake;
import org.firstinspires.ftc.teamcode.systems.IntakeSensor;
import org.firstinspires.ftc.teamcode.systems.Rampa;
import org.firstinspires.ftc.teamcode.systems.Shooter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public abstract class BaseAuto extends LinearOpMode {

    private final int FIRST_SHOOTING_TIME = 850;
    private final int MAX_INBETWEEN_BALL_DELAY = 450;
    private final int GARDEN_EXTRACT_TIME = 1000;
    private final int FLOWER_EXTRACT_TIME = 2000;
    public final int ALLIANCE_ROBOT_FIRST_TIP_DELAY = 5000;
    public final int MAX_GARDEN_TRANSFER_RUNTIME = 2000;
    public final int MAX_FLOWER_TRANSFER_RUNTIME = 2000;

    protected PinpointDrive drive;
    protected Intake intake;
    protected Rampa rampa;
    protected Shooter shooter;
    protected IntakeSensor intakeSensor;

    protected boolean isTeamRed = true; // var care decide unde pe teren ne situam, in simetric fata de ce echipa; Normalul e rosu

    protected List<FieldPoint> validStartingPoints = new ArrayList<>();

    FieldPoint startPoint = FieldPoint.START_NORMAL1; // selected starting point
    FieldPoint parkPoint = FieldPoint.PARCARE_CENTRU; // selected park point

    protected VelConstraint normal_vel = new MinVelConstraint(Arrays.asList( // viteza normala de mers
            new TranslationalVelConstraint(25),
            new AngularVelConstraint(Math.PI)
    ));
    protected VelConstraint slow_vel = new MinVelConstraint(Arrays.asList( // viteza folosita cand vrem sa fim mai precisi
            new TranslationalVelConstraint(15),
            new AngularVelConstraint(Math.PI/2)
    ));

    @Override
    public final void runOpMode() {
        intake = new Intake(hardwareMap);
        rampa = new Rampa(hardwareMap);
        shooter = new Shooter(hardwareMap);
        intakeSensor = new IntakeSensor(hardwareMap);

        onInit();

        waitForStart();
        if (isStopRequested()) return;

        onRun();
    }

    protected void onInit() {
        // Se da overide dupa caz
    }

    protected abstract void onRun();

    // -------- FUNCTII SPECIALE --------------------
    protected void executeShootingCycle(){
        // pregatim shooterul & asteptam
        shooter.spinUp();
        ///while(!shooter.at_speed() && opModeIsActive() && !isStopRequested()){}

        // pornim transferul pt a trage
        shooter.turnTransferOn();
        intake.turnOn();

        /**
        // asteptam si ne asiguram ca a iesit tot polenul
        sleep(FIRST_SHOOTING_TIME);

        // pt fiecare data cand nu mai detectam o bila la senzor, pornim un timer
        // daca timerul ala trece de un threshold,
        // inseamna ca nu mai avem nicio bila in asteptare care inca nu a ajuns la shooter
        // asadar oprim shooterul si iesim din functie
        ElapsedTime inBetweenBallTimer = new ElapsedTime();
        while(inBetweenBallTimer.milliseconds() < MAX_INBETWEEN_BALL_DELAY &&  opModeIsActive() && !isStopRequested()){
            while(intakeSensor.ballDetected() && opModeIsActive() && !isStopRequested()){inBetweenBallTimer.reset();}
        }
        **/

        intake.turnReverse();
        sleep(1000);
        intake.turnOff();

        // ne intoarcem la normal
        shooter.stop_shooter();
        shooter.turnTransferOff();
        intake.turnOff();
    }

    protected void executeNewFeedingCycle(int waiting_time){
        // pornim intake-ul & transferul(mai intai asigurandu-ne) prima data
        if(!intakeSensor.ballDetected()) shooter.turnTransferOn();
        intake.turnOn();

        // asteptam prima bila sa ajunga in ultima pozitie, cu un timer pt siguranta daca nu mai ajungem niciodata la conditie
        ElapsedTime transferActiveTimer = new ElapsedTime();
        while(!intakeSensor.ballDetected() && transferActiveTimer.milliseconds() < 2000 && opModeIsActive() && !isStopRequested());

        // oprim transferul
        shooter.turnTransferOff();

        // asteptam restul timpului pt a colecta restul bilelor
        sleep(waiting_time);

        // oprim intake-ul ramas
        intake.turnOff();
    }

    protected void extractGardenPollen(){
        moveTo(FieldPoint.PREGATIRE_GRADINA, normal_vel);

        Thread feederThread = new Thread(() -> {
            try {
                // pornim intake-ul & transferul(mai intai asigurandu-ne) prima data
                if (!intakeSensor.ballDetected()) shooter.turnTransferOn();
                intake.turnOn();

                // asteptam prima bila sa ajunga in ultima pozitie, cu un timer pt siguranta daca nu mai ajungem niciodata la conditie
                ElapsedTime transferActiveTimer = new ElapsedTime();
                while (!intakeSensor.ballDetected() && transferActiveTimer.milliseconds() < MAX_GARDEN_TRANSFER_RUNTIME && opModeIsActive() && !isStopRequested()){}

                // oprim transferul
                shooter.turnTransferOff();

                // asteptam restul timpului pt a colecta restul bilelor
                Thread.sleep(GARDEN_EXTRACT_TIME);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            finally {
                // oprim intake-ul ramas
                intake.turnOff();

                shooter.turnTransferOff();

            }
        });

        feederThread.start();

        moveTo(FieldPoint.GRADINA, slow_vel);
        moveTo(FieldPoint.TERMINAT_GRADINA, slow_vel);

        try {
            feederThread.join();
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    protected void extractFlowerPollen(FieldPoint flowerPoint){
        Thread feederThread = new Thread(() -> {
            try {
                // pornim intake-ul & transferul(mai intai asigurandu-ne) prima data
                if(!intakeSensor.ballDetected()) shooter.turnTransferOn();
                intake.turnOn();

                // asteptam prima bila sa ajunga in ultima pozitie, cu un timer pt siguranta daca nu mai ajungem niciodata la conditie
                ElapsedTime transferActiveTimer = new ElapsedTime();
                while(!intakeSensor.ballDetected() && transferActiveTimer.milliseconds() < MAX_FLOWER_TRANSFER_RUNTIME && opModeIsActive() && !isStopRequested());

                // oprim transferul
                shooter.turnTransferOff();

                // asteptam restul timpului pt a colecta restul bilelor
                Thread.sleep(FLOWER_EXTRACT_TIME);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally{
                // oprim intake-ul ramas
                intake.turnOff();

                shooter.turnTransferOff();
            }
        });

        rampa.turnOn();
        if(flowerPoint == FieldPoint.FLOWER_NORMAL){
            moveTo(FieldPoint.PREGATIRE_FLOWER_NORMAL, normal_vel);
            feederThread.start();
            moveTo(FieldPoint.FLOWER_NORMAL, slow_vel);

        } else if (flowerPoint == FieldPoint.FLOWER_OPUS) {
            moveTo(FieldPoint.PREGATIRE_FLOWER_OPUS, normal_vel);
            feederThread.start();
            moveTo(FieldPoint.FLOWER_OPUS, slow_vel);

        }

        try {
            feederThread.join();
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        // sa nu uitam sa oprim extractorul dupa urmatoarea miscare
    }

    protected void park(){
        moveTo(parkPoint, normal_vel);
    }

    protected void stopAll(){
        rampa.turnOff();
        shooter.turnTransferOff();
        shooter.stop_shooter();
        intake.turnOff();
        drive.setDrivePowers(new PoseVelocity2d(new Vector2d(0.0, 0.0), 0.0));
    }

    protected void moveTo(FieldPoint point){
        Actions.runBlocking(
                    drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(point.toTeamPose(isTeamRed).position, point.toTeamPose(isTeamRed).heading.toDouble())
                        .build()
        );
    }

    protected void moveTo(FieldPoint point, VelConstraint vel){
        Actions.runBlocking(
                    drive.actionBuilder(drive.pose)
                        .strafeToLinearHeading(point.toTeamPose(isTeamRed).position, point.toTeamPose(isTeamRed).heading.toDouble(), vel)
                        .build()
        );
    }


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