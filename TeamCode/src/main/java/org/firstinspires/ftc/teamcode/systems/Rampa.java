package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Rampa {

    Servo rampa_servo;

    double activat = 1.00;
    double ridicat = 0.50;

    public Rampa(HardwareMap hw){
        rampa_servo = hw.get(Servo.class, "floare");
        rampa_servo.setPosition(ridicat);
    }

    public void turnOn(){
        rampa_servo.setPosition(activat);
    }
    public void turnOff(){
        rampa_servo.setPosition(ridicat);
    }
    public void setPosition(double pos){
        rampa_servo.setPosition(pos);
    }

}
