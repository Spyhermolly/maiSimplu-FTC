package org.firstinspires.ftc.teamcode.OpMode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.PinpointDrive;
import org.firstinspires.ftc.teamcode.systems.Extractor;

@TeleOp(name = "TeleopMelvin", group = "teleop")
public class TeleopMelvin extends LinearOpMode {

    private PinpointDrive drive;
    private Extractor extractor;

    // TODO LUNI: adauga subsistemele / motoarele / senzorii reali dupa ce iti arata proiectantul
    // Ex: Intake, Transfer, Lift, Shooter, senzori jos/sus

    private boolean extractorOn = false;
    private boolean shooterSpinning = false;
    private boolean autoTransferEnabled = true; // TODO LUNI: activezi/dezactivezi logica senzorilor

    @Override
    public void runOpMode() throws InterruptedException {
        drive = new PinpointDrive(hardwareMap, new Pose2d(new Vector2d(0.0, 0.0), 0.0), false);
        extractor = new Extractor(hardwareMap);

        // TODO LUNI: initializeaza motoarele (intake, transfer, lift, shooter) si senzorii jos/sus

        Edge extractorEdge = new Edge();
        Edge shooterEdge = new Edge();
        Edge autoTransferEdge = new Edge();

        waitForStart();

        while (opModeIsActive()) {
            // --------------- ROADRUNNER ---------
            drive.updatePoseEstimate();
            drive.setDrivePowers(new PoseVelocity2d(
                    new Vector2d(-gamepad1.left_stick_y, -gamepad1.left_stick_x),
                    -gamepad1.right_stick_x
            ));

            // --------------- EXTRACTOR ---------
            if (extractorEdge.rising(gamepad1.circle)) {
                extractorOn = !extractorOn;
                if (extractorOn) {
                    extractor.turnOn();
                } else {
                    extractor.turnOff();
                }
            }

            // --------------- SHOOTER ---------
            if (shooterEdge.rising(gamepad1.triangle)) {
                shooterSpinning = !shooterSpinning;
                // TODO LUNI: shooter.spinUp() / shooter.stop_shooter()
            }

            // --------------- INTAKE & TRANSFER ---------
            double intakeCmd = gamepad1.right_trigger - gamepad1.left_trigger;
            // TODO LUNI: aplica intakeCmd pe motorul de intake

            if (autoTransferEdge.rising(gamepad1.square)) {
                autoTransferEnabled = !autoTransferEnabled;
            }

            // TODO LUNI: cand ai senzorul jos si senzorul sus:
            // - daca intra element la senzorJos -> porneste transferul
            // - cand ajunge la senzorSus -> opreste transferul (sau pregateste pentru shooter)
            // Pana atunci, poti folosi bumpers / dpad ca override manual

            // --------------- LIFT ---------
            if (gamepad1.dpad_up) {
                // TODO LUNI: liftUp()
            } else if (gamepad1.dpad_down) {
                // TODO LUNI: liftDown()
            }

            // Telemetry clar pentru testare rapida luni
            telemetry.addData("Extractor ", extractorOn ? "ON" : "OFF");
            telemetry.addData("Shooter ", shooterSpinning ? "ON" : "OFF");
            telemetry.addData("Auto Transfer ", autoTransferEnabled ? "ON" : "OFF");
            telemetry.addData("Intake cmd ", "%.2f", intakeCmd);
            telemetry.addData("Pose (X, Y, H)", "%.1f, %.1f, %.1f°",
                    drive.pose.position.x,
                    drive.pose.position.y,
                    Math.toDegrees(drive.pose.heading.toDouble()));
            telemetry.update();
        }

        // Oprire
        extractor.turnOff();
        drive.setDrivePowers(new PoseVelocity2d(new Vector2d(0.0, 0.0), 0.0));
        // TODO LUNI: opreste motoarele de intake, transfer, lift, shooter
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