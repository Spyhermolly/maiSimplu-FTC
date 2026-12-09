package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class extractor {

    Servo extractor_servo;

    double pornit = 0.93;
    double ridicat = 0.39;

    public extractor(HardwareMap hw){
        extractor_servo = hw.get(Servo.class, "floare");
        extractor_servo.setPosition(ridicat);
    }

    public void turnOn(){
        extractor_servo.setPosition(pornit);
    }

    public void turnOff(){
        extractor_servo.setPosition(ridicat);
    }

    public void setPosition(double pos){
        extractor_servo.setPosition(pos);
    }

}
