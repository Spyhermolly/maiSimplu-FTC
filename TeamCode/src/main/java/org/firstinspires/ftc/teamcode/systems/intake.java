package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intake {

    public DcMotor motor_intake;

    public intake(HardwareMap hw){
        motor_intake = hw.get(DcMotor.class, "intake");
        motor_intake.setDirection(DcMotorSimple.Direction.FORWARD);
        motor_intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor_intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void turnOn(double direction){
        motor_intake.setPower(direction);
    }

    public void turnOff(){
        motor_intake.setPower(0);
    }

}
