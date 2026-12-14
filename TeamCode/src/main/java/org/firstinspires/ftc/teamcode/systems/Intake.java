package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    private double INTAKE_RUNNING_POWER = 1;

    public DcMotor motor_intake;

    public Intake(HardwareMap hw){
        motor_intake = hw.get(DcMotor.class, "intake");
        motor_intake.setDirection(DcMotorSimple.Direction.FORWARD);
        motor_intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor_intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setDirection(double direction){
        motor_intake.setPower(direction);
    }
    public void turnReverse(){
        motor_intake.setPower(-INTAKE_RUNNING_POWER);
    }
    public void turnOn(){
        motor_intake.setPower(INTAKE_RUNNING_POWER);
    }
    public void turnOff(){
        motor_intake.setPower(0);
    }

}
