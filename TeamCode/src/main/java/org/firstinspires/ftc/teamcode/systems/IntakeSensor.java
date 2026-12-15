package org.firstinspires.ftc.teamcode.systems;

import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class IntakeSensor {
    private ColorSensor sensor_intake;
    private final double MIN_DISTANCE_CM = 10;

    public IntakeSensor(HardwareMap hw){
        sensor_intake = hw.get(ColorSensor.class, "intake_sensor");
    }

    public double getDistanceCM(){
        DistanceSensor distanceSensor = (DistanceSensor)sensor_intake;
        return distanceSensor.getDistance(DistanceUnit.CM);
    }

    public boolean ballDetected(){
        return getDistanceCM() < MIN_DISTANCE_CM;
    }

}
