package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Rampa {

    Servo rampa_servo;

    boolean activat = false;

    double jos = 1.00;
    double sus = 0.50;

    public Rampa(HardwareMap hw){
        rampa_servo = hw.get(Servo.class, "floare");
        rampa_servo.setPosition(sus);
    }

    public void turnOn(){rampa_servo.setPosition(jos);}
    public void turnOff(){
        rampa_servo.setPosition(jos);
    }
    public void setPosition(double pos){
        rampa_servo.setPosition(pos);
    }
    public void toggle(){if (activat) turnOff(); else turnOff(); }


}
