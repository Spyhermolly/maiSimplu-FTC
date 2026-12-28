package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "_RED_complex_pasiv", group = "auto")
public class _RED_complex_pasiv extends BaseAuto {

    @Override
    protected void onInit(){

        isTeamRed = true;

        startPoint = FieldPoint.START_NORMAL2;
        parkPoint = FieldPoint.PARCARE_PARTEA_DREAPTA;

        drive = new PinpointDrive(hardwareMap, startPoint.toTeamPose(isTeamRed), true);

    }

    @Override
    protected void onRun(){

        // primul tip
        moveTo(FieldPoint.SCORARE_NORMAL, slow_vel);
        executeShootingCycle();

        // parcam la pozitia de parcare si lasam aliatul sa termine tipurile
        park();
        stopAll();
    }
}
