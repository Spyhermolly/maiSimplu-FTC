package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Shooter {

    public double TARGET_VEL = 1500; // TODO DE LUAT
    public double MIN_VEL = 1400; // TODO DE LUAT

    public double TRANSFER_RUNNING_POWER = 1;

    private DcMotorEx motor_shooter;
    private DcMotor   motor_transfer;

    private static final PIDFCoefficients PIDF =
            new PIDFCoefficients(450, 0, 1, 11); // TODO DE LUAT

    public Shooter(HardwareMap hw){
        motor_shooter = hw.get(DcMotorEx.class, "shooter");
        motor_shooter.setDirection(DcMotor.Direction.FORWARD);
        motor_shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor_shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        motor_transfer = hw.get(DcMotor.class, "transfer");
        motor_transfer.setDirection(DcMotor.Direction.FORWARD);
        motor_transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor_transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public boolean at_speedTo(double speed) {return motor_shooter.getVelocity() >= speed;}
    public boolean at_speed() {return motor_shooter.getVelocity() >= MIN_VEL;}
    public void spinUp(){motor_shooter.setVelocity(TARGET_VEL);}
    public void spinTo(double vel) {motor_shooter.setVelocity(vel);}
    public void stop_shooter(){motor_shooter.setVelocity(0);}

    public void turnTransferReverse(){motor_transfer.setPower(-TRANSFER_RUNNING_POWER);}
    public void turnTransferOn(){motor_transfer.setPower(TRANSFER_RUNNING_POWER);}
    public void turnTransferOff(){motor_transfer.setPower(0);}
    public void setTransferPower(double power){motor_transfer.setPower(power);}
}
