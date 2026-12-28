package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

public class Shooter {

    private DcMotorEx motor_fly;
    private DcMotor   motor_transfer;
    private Servo     blocator;

    private double TRANSFER_RUNNING_POWER = 1;

    public static double TARGET_VEL = 2150;
    public static double TOL = 40;

    public static double kP = 0.00045, kI = 0.0, kD = 0.0;
    public static double kS = 0.01, kV = 0.000479, kA = 0.0;
    public static double ALPHA = 0.3 , SLEW = 10.0, MAX_I = 0.2, MAX_PWR = 1.0;

    public double block = 0.8, unblock = 1.0;
    private boolean running = false;
    public double P = 380;
    public double I = 0;
    public double F = 17;
    public double D = 4.3;

    public Shooter(HardwareMap hw) {
        motor_fly = hw.get(DcMotorEx.class,"shooter1");
        motor_fly.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor_fly.setVelocityPIDFCoefficients(P,I,D,F);

        motor_transfer = hw.get(DcMotor.class, "transfer");
        motor_transfer.setDirection(DcMotor.Direction.FORWARD);
        motor_transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor_transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        blocator = hw.get(Servo.class, "blocator");
    }

    public void stop_all(){
        stop_shooter();
        stop_transfer();
        blocat();
    }

    // FLYWHEEL
    public void stop_shooter(){ motor_fly.setVelocity(0);}
    public void spinUp(){motor_fly.setVelocity(TARGET_VEL);}
    public void setVel(double vel){ motor_fly.setVelocity(vel);}
    public boolean atSpeed(){return motor_fly.getVelocity() >= TARGET_VEL-TOL;}
    public double getRPM() {return motor_fly.getVelocity();}

    // TRANSFER
    public void reverse_transfer(){motor_transfer.setPower(-TRANSFER_RUNNING_POWER);}
    public void power_transfer(){motor_transfer.setPower(TRANSFER_RUNNING_POWER);}
    public void stop_transfer(){motor_transfer.setPower(0);}
    public void setTransferPower(double power){motor_transfer.setPower(power);}

    //BLOCATOR
    public void blocat()   { blocator.setPosition(block); }
    public void deblocat() { blocator.setPosition(unblock); }

}
