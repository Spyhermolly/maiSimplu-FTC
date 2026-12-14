package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Extractor {

    Servo extractor_servo;

    double activat = 1.00;
    double ridicat = 0.50;

    public Extractor(HardwareMap hw){
        extractor_servo = hw.get(Servo.class, "floare");
        extractor_servo.setPosition(ridicat);
    }

    public void turnOn(){
        extractor_servo.setPosition(activat);
    }
    public void turnOff(){
        extractor_servo.setPosition(ridicat);
    }
    public void setPosition(double pos){
        extractor_servo.setPosition(pos);
    }

}
