package org.firstinspires.ftc.teamcode.OpMode;

import static java.lang.Thread.sleep;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.PinpointDrive;
import org.firstinspires.ftc.teamcode.math.TuretaAutoAim;
import org.firstinspires.ftc.teamcode.systems.Rampa;
import org.firstinspires.ftc.teamcode.systems.Intake;
import org.firstinspires.ftc.teamcode.systems.IntakeSensor;
import org.firstinspires.ftc.teamcode.systems.Shooter;

@TeleOp(name = "TeleopMelvin", group = "teleop")
public class TeleopMelvin extends LinearOpMode {

    public static double TURETA_STEP   = 0.02;
    public static double TURETA_CENTRU = 0.5;

    public static double TARGET_X = 45;
    public static double TARGET_Y = -1.5;
    private volatile double turetaPoz = TURETA_CENTRU;

    private PinpointDrive drive;
    private Rampa         rampa;
    private Shooter       shooter;
    private Intake        intake;
    private IntakeSensor  intakeSensor;

    enum State {ALIMENTARE, SCORARE}
    private volatile State currentState = State.ALIMENTARE;

    @Override
    public void runOpMode() throws InterruptedException {
        // INIT
        rampa        = new Rampa(hardwareMap);
        shooter      = new Shooter(hardwareMap);
        intake       = new Intake(hardwareMap);
        intakeSensor = new IntakeSensor(hardwareMap);

        drivetrainThread thread2Class = new drivetrainThread();
        Thread thread2 = new Thread(thread2Class);

        shooter.stop_all();
        turetaPoz = TURETA_CENTRU;
        thread2Class.autoAim.getTureta().setPoz(TURETA_CENTRU);
        rampa.turnOff();

        Edge spinEdge     = new Edge();
        Edge shooterEdge  = new Edge();
        Edge rampaEdge    = new Edge();
        Edge blocatorEdge = new Edge();
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();
        thread2.start();

        try{
            while (opModeIsActive()) {

                // --------------- RAMPA ---------
                if (rampaEdge.rising(gamepad1.triangle)) rampa.toggle();

                // --------------- SHOOTER ---------
                if (shooterEdge.rising(gamepad1.left_bumper)) {
                    // dam toggle la shooter
                    if (currentState == State.ALIMENTARE) currentState = State.SCORARE;
                    else if (currentState == State.SCORARE) currentState = State.ALIMENTARE;

                    if (currentState == State.SCORARE) {
                        shooter.spinUp();
                    } else {
                        shooter.stop_shooter();
                    }
                }

                // --------------- INTAKE & TRANSFER ---------
                double triggerCmd = gamepad1.left_trigger - gamepad1.right_trigger;
                switch (currentState) {
                    case ALIMENTARE:
                        if (Math.abs(triggerCmd) > 0.05) { // threshold
                            intake.setDirection(triggerCmd);
                            if (intakeSensor.ballDetected()) {
                                // transfer invalid
                                shooter.stop_transfer();
                            } else {
                                // transfer valid
                                shooter.setTransferPower(triggerCmd);
                            }
                        } else {
                            intake.turnOff();
                            shooter.stop_transfer();
                        }

                        // mod scorare
                        shooter.stop_all();

                        if (spinEdge.rising(gamepad1.left_bumper) || (intakeSensor.ballDetected())) {
                            shooter.spinUp();
                            shooterEdge.reset(gamepad1.cross);
                            blocatorEdge.reset(gamepad1.circle);
                            currentState = State.SCORARE;
                        }
                        break;
                    case SCORARE:
                        shooter.spinUp(); // ne asiguram ca shooterul e pornit

                        // avem posibilitatea sa deblocam shooterul manual
                        if (blocatorEdge.rising(gamepad1.circle)) {
                            shooter.deblocat();
                        }

                        // tragem
                        if (gamepad1.right_bumper && shooter.atSpeed()) {
                            shoot();
                            shooter.stop_all();
                            currentState = State.ALIMENTARE;
                            break;
                        }
                        // iesim din modul de scorare
                        if (spinEdge.rising(gamepad1.left_bumper)) {
                            shooter.stop_all();
                            currentState = State.ALIMENTARE;
                            break;
                        }

                        if (triggerCmd < 0.05) { // threshold
                            // reverse
                            intake.setDirection(triggerCmd);
                            shooter.setTransferPower(triggerCmd);
                        }
                        break;
                }

                double rpm = shooter.getRPM();
                telemetry.addData("State", currentState);
                telemetry.addData("RPM", shooter.getRPM());
                telemetry.addData("Tureta ", thread2Class.autoAim.isEnabled() ? "AUTO" : "MANUAL");
                telemetry.addData("X", "%.2f", thread2Class.pozitie_x());
                telemetry.addData("Y", "%.2f", thread2Class.pozitie_y());
                telemetry.addData("Heading", "%.2f", thread2Class.pozitie_heading());
                telemetry.update();
            }
    } finally {
        thread2.interrupt();
        try {
            thread2.join(200);
        } catch (InterruptedException ignored) {
        }
        thread2Class.drive.setDrivePowers(new PoseVelocity2d(new Vector2d(0, 0), 0));
        intake.turnOff();
        shooter.stop_all();
    }
}

    public void shoot() {
        shooter.deblocat();
        sleep(100);
        shooter.power_transfer();
        intake.turnOn();
        sleep(750);
        shooter.stop_transfer();
        intake.turnOff();
        sleep(250);
        shooter.blocat();
        sleep(150);
    }

    public static final class Edge {
        private boolean prev = false;

        public boolean rising(boolean now) {
            boolean r = now && !prev;
            prev = now;
            return r;
        }

        void reset(boolean value) {
            prev = value;
        }
    }

    public class drivetrainThread implements Runnable {
        final PinpointDrive drive =
                new PinpointDrive(hardwareMap, new Pose2d(new Vector2d(0.0, 0.0), 0), true);
        final TuretaAutoAim autoAim = new TuretaAutoAim(hardwareMap, drive);

        volatile boolean inRaza = false;

        private final Edge autoEdge = new Edge();
        private final Edge resetEdge = new Edge();

        public double pozitie_x() {
            return drive.pose.position.x;
        }

        public double pozitie_y() {
            return drive.pose.position.y;
        }

        public double pozitie_heading() {
            return Math.toDegrees(drive.pose.heading.toDouble());
        }

        @Override
        public void run() {
            while (opModeIsActive() && !Thread.currentThread().isInterrupted()) {
                drive.setDrivePowers(new PoseVelocity2d(
                        new Vector2d(-gamepad1.left_stick_y, -gamepad1.left_stick_x),
                        -gamepad1.right_stick_x));

                PoseVelocity2d velocity = drive.updatePoseEstimate();

                updateTureta(velocity);
                if (resetEdge.rising(gamepad1.dpad_up)) {
                    drive.pose = new Pose2d(new Vector2d(0.0, 0.0), 0);
                }

                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }

        private void updateTureta(PoseVelocity2d velocity) {
            autoAim.setTarget(TARGET_X, TARGET_Y);
            autoAim.setVelocity(velocity);
            inRaza = autoAim.calculate();
            if (autoEdge.rising(gamepad1.square)) {
                autoAim.toggle();
                turetaPoz = TURETA_CENTRU;
            }
            if (currentState != State.SCORARE) {
                return;
            }

            if (autoAim.isEnabled()) {
                autoAim.move();
            } else {
                double poz = turetaPoz;
                turetaPoz = Range.clip(poz, 0.0, 1.0);
                autoAim.getTureta().setPoz(turetaPoz);
            }
        }
    }
}