package org.firstinspires.ftc.teamcode.OpMode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.PinpointDrive;
import org.firstinspires.ftc.teamcode.systems.Extractor;
import org.firstinspires.ftc.teamcode.systems.Intake;

@TeleOp(name = "Teleop", group = "teleop")
public class Teleop extends LinearOpMode {

    private Intake intake;
    private Extractor extractor;
    public enum intakeState {STOPPED, PULL, PUSH}
    public boolean toggledExtractor = false;

    @Override
    public void runOpMode() throws InterruptedException {
        extractor = new Extractor(hardwareMap);
        intake = new Intake(hardwareMap);
        intakeState currentIntakeState = intakeState.STOPPED;

        PinpointDrive drive = new PinpointDrive(hardwareMap, new Pose2d(new Vector2d(0, 0), Math.toRadians(0)),true);
        waitForStart();

        while(opModeIsActive()) {

            // Intake
            if(gamepad1.right_trigger > .1){
                currentIntakeState = intakeState.PUSH;
            }
            else if(gamepad1.left_trigger > .1){
                currentIntakeState = intakeState.PULL;
            }
            else{
                currentIntakeState = intakeState.STOPPED;
            }

            switch (currentIntakeState){
                case PUSH:
                    intake.setDirection(gamepad1.right_trigger);
                    break;
                case PULL:
                    intake.setDirection(-gamepad1.left_trigger);
                    break;
                case STOPPED:
                    intake.turnOff();
                    break;
            }


            if(gamepad1.circle) {
                toggledExtractor = !toggledExtractor;

                if(toggledExtractor){
                    extractor.turnOn();
                }
                else{
                    extractor.turnOff();
                }
                sleep(200);
            }

            // Mecanum
            drive.setDrivePowers(new PoseVelocity2d(
                    new Vector2d(
                            -gamepad1.left_stick_y,
                            -gamepad1.left_stick_x
                    ),
                    -gamepad1.right_stick_x
            ));
            drive.updatePoseEstimate();

        }

    }
}