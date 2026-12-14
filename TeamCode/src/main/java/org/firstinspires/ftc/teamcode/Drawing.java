package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.canvas.Canvas;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

public final class Drawing {
    public static final double EXTRACTOR_EXTRA_LENGHT = 2.5; // lungime adaugata cand extractorul e pornit
    public static final double ROBOT_LENGTH = 8.47; // lungime fata-spate/2
    public static final double ROBOT_WIDTH = 7.48; // latime stanga-dreapta/2
    public static final double ROBOT_AVEARAGE_RADIUS = (ROBOT_LENGTH+ROBOT_WIDTH)/2;


    private Drawing() {}


    public static void drawRobot(Canvas c, Pose2d t) {


        c.setStrokeWidth(1);
        c.strokeCircle(t.position.x, t.position.y, ROBOT_AVEARAGE_RADIUS);

        Vector2d halfv = t.heading.vec().times(0.5 * ROBOT_AVEARAGE_RADIUS);
        Vector2d p1 = t.position.plus(halfv);
        Vector2d p2 = p1.plus(halfv);
        c.strokeLine(p1.x, p1.y, p2.x, p2.y);
    }
}
