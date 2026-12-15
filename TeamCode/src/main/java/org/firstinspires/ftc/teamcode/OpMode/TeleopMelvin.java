package org.firstinspires.ftc.teamcode.OpMode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.PinpointDrive;
import org.firstinspires.ftc.teamcode.systems.Rampa;
import org.firstinspires.ftc.teamcode.systems.Intake;
import org.firstinspires.ftc.teamcode.systems.IntakeSensor;
import org.firstinspires.ftc.teamcode.systems.Shooter;

@TeleOp(name = "TeleopMelvin", group = "teleop")
public class TeleopMelvin extends LinearOpMode {

    private PinpointDrive drive;
    private Rampa rampa;
    private Shooter shooter;
    private Intake intake;
    private IntakeSensor intakeSensor;

    private boolean rampaOn = false;
    private boolean shooterSpinning = false;

    @Override
    public void runOpMode() throws InterruptedException {
        drive = new PinpointDrive(hardwareMap, new Pose2d(new Vector2d(0.0, 0.0), 0.0), false);
        rampa = new Rampa(hardwareMap);
        shooter = new Shooter(hardwareMap);
        intake = new Intake(hardwareMap);
        intakeSensor = new IntakeSensor(hardwareMap);

        Edge rampaEdge = new Edge();
        Edge shooterEdge = new Edge();

        boolean isTransferActive = false;

        rampa.turnOff();

        waitForStart();

        while (opModeIsActive()) {

            // --------------- ROADRUNNER ---------
            drive.updatePoseEstimate();
            drive.setDrivePowers(new PoseVelocity2d(
                    new Vector2d(-gamepad1.left_stick_y, -gamepad1.left_stick_x),
                    -gamepad1.right_stick_x
            ));

            // --------------- RAMPA ---------
            if (rampaEdge.rising(gamepad1.circle)) {
                rampaOn = !rampaOn;
                if (rampaOn) {
                    rampa.turnOn();
                } else {
                    rampa.turnOff();
                }
            }

            // --------------- SHOOTER ---------
            if (shooterEdge.rising(gamepad1.left_bumper)) {
                // dam toggle la shooter
                shooterSpinning = !shooterSpinning;

                if (shooterSpinning){
                    shooter.spinUp();
                }
                else{
                    shooter.stop_shooter();
                }
            }

            // --------------- INTAKE & TRANSFER ---------
            intake.setDirection(gamepad1.right_trigger - gamepad1.left_trigger);
            if(!intakeSensor.ballDetected() && gamepad1.right_trigger + gamepad1.left_trigger > 0.05){
                // pornim transferul NUMAI daca nu avem bila pe ultima pozitie
                shooter.setTransferPower(gamepad1.right_trigger - gamepad1.left_trigger);
                isTransferActive =  true;
            }
            else if(intakeSensor.ballDetected()) isTransferActive = false; // transferul nu trebuie sa fie pornit

            // --------------- ALIMENTARE SHOOTER ---------
            if (gamepad1.right_bumper) {
                intake.turnOn();
                shooter.turnTransferOn();
                isTransferActive = true;
            }


            if(!isTransferActive) shooter.turnTransferOff(); // ne asiguram ca oprim transferul daca nu are de ce sa fie activat

        }

        // Oprire
        rampa.turnOff();
        shooter.turnTransferOff();
        shooter.stop_shooter();
        intake.turnOff();
        drive.setDrivePowers(new PoseVelocity2d(new Vector2d(0.0, 0.0), 0.0));

    }

    public static final class Edge
    {
        private boolean prev = false;

        public boolean rising(boolean now)
        {
            boolean r = now && !prev;
            prev = now;
            return r;
        }
    }
}