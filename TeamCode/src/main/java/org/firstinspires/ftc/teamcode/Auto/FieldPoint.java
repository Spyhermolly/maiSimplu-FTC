package org.firstinspires.ftc.teamcode.Auto;

import static org.firstinspires.ftc.teamcode.Drawing.EXTRACTOR_EXTRA_LENGHT;
import static org.firstinspires.ftc.teamcode.Drawing.ROBOT_LENGTH;
import static org.firstinspires.ftc.teamcode.Drawing.ROBOT_WIDTH;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

public enum FieldPoint {

    /*
    
      0 deg = DREAPTA
    +90 deg = SUS
    180 deg = STANGA
    -90 deg = JOS

     */

    // ------- POZITII START ------
    START_NORMAL1("START", -48.0+ROBOT_WIDTH, -48.0-ROBOT_LENGTH, 90.0),
    START_NORMAL2("START", 0.0-ROBOT_WIDTH, -72.0+ROBOT_LENGTH, 90.0),

    START_OPUS1("START", -48.0+ROBOT_WIDTH, 72.0-ROBOT_LENGTH, -90.0),
    START_OPUS2("START", 0.0-ROBOT_WIDTH, 72.0-ROBOT_LENGTH, -90.0),

    START_LANGA_PARCARE_DREAPTA("START", -72.0+ROBOT_WIDTH, 0.0+ROBOT_LENGTH, 90.0),
    START_LANGA_PARCARE_STANGA("START", -72.0+ROBOT_WIDTH, 72.0-ROBOT_LENGTH, -90.0),

    // ------- POZITII PARCARE -----
    PARCARE_PARTEA_DREAPTA("PARCARE", -60.0, 24.0, 180.0),
    PARCARE_PARTEA_STANGA("PARCARE", -60.0, 48.0, 180.0),
    PARCARE_CENTRU("PARCARE", -60.0, 36.0, 180.0),

    // ------- POZITII SCORARE ------
    SCORARE_NORMAL("SCOR", -24.0-ROBOT_WIDTH, -72.0+ROBOT_LENGTH, 65.0), // TODO: De luat pozitia corecta
    PREGATIRE_SCORARE_NORMAL("SCOR", -48.0, -24.0, 0.0),

    SCORARE_OPUS("SCOR", -24.0, 48.0+ROBOT_LENGTH, -65.0), // TODO: De luat pozitia corecta
    PREGATIRE_SCORARE_OPUS("SCOR", -48.0, 24.0, 0.0),

    // ------- POZITII FLOWER ------
    FLOWER_NORMAL("FLOWER", -72.0+ROBOT_LENGTH+EXTRACTOR_EXTRA_LENGHT, -24.0, 180.0),
    PREGATIRE_FLOWER_NORMAL("FLOWER", -48.0+ROBOT_LENGTH+EXTRACTOR_EXTRA_LENGHT, -24.0, 180.0),
    FLOWER_OPUS("FLOWER", -24.0, 72.0-ROBOT_LENGTH-EXTRACTOR_EXTRA_LENGHT, 90.0),
    PREGATIRE_FLOWER_OPUS("FLOWER", -24.0, 48.0, 90.0),

    // ------- POZITII GRADINA ------
    PREGATIRE_GRADINA("GRADINA", -48+ROBOT_LENGTH, -72+ROBOT_WIDTH, 180.0),
    GRADINA("GRADINA", -72+ROBOT_LENGTH, -72.0+ROBOT_WIDTH, -145.0),
    TERMINAT_GRADINA("GRADINA", -72+ROBOT_LENGTH, -72.0+ROBOT_WIDTH, -180.0);

    public final String category;
    public final double x;
    public final double y;
    public final double headingDegrees;

    FieldPoint(String category, double x, double y, double headingDegrees) {
        this.category = category;
        this.x = x;
        this.y = y;
        this.headingDegrees = headingDegrees;
    }

    public Pose2d getTeamPose(Pose2d pose, boolean isTeamRed){
        // primim o pozitie normala
        // returnam aceaasi pozitie daca suntem rosii
        // returnam simetricul/opsul pozitiei daca suntem albastrii

        if(!isTeamRed){
            return new Pose2d(new Vector2d(-pose.position.x, -pose.position.y),
                    pose.heading.plus(Math.toRadians(180)));
        }

        return pose;

    }

    public Pose2d toPose() {
        return new Pose2d(x, y, Math.toRadians(headingDegrees));
    }

    public Pose2d toTeamPose(boolean isTeamRed) {
        return getTeamPose(new Pose2d(x, y, Math.toRadians(headingDegrees)), isTeamRed);
    }

}
