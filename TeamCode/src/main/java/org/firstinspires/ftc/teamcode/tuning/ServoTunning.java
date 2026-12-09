package org.firstinspires.ftc.teamcode.tuning;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name = "Servo Tuning")
public class ServoTunning extends LinearOpMode {

    public static double TARGET_POS = 0.5;

    @Override
    public void runOpMode() throws InterruptedException {
        FtcDashboard dashboard = FtcDashboard.getInstance();
        HardwareMap hm= hardwareMap;
        Servo servo;
        servo = hm.get(Servo.class, "floare");
        servo.setPosition(TARGET_POS);

        waitForStart();

        while(opModeIsActive()){
            servo.setPosition(TARGET_POS);

            TelemetryPacket packet = new TelemetryPacket();
            packet.put("Target Pos", TARGET_POS);
            packet.put("Current Pos", servo.getPosition());

            dashboard.sendTelemetryPacket(packet);
        }
    }
}
