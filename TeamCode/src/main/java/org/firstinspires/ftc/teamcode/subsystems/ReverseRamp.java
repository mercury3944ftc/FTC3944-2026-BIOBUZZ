/*

package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;

@SuppressWarnings("unused")
public class ReverseRamp {
    private final Servo flipper;
    public static final double UP = 1;
    public static final double DOWN = -1;

    public ReverseRamp(Servo s) {
        this.flipper = s;
    }

    public void raise() {
        flipper.setPosition(UP);
    }

    public void lower() {
        flipper.setPosition(DOWN);
    }
}
*/
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.Servo;

public class ReverseRamp {
    private final Servo flipper;

    //Tune values as needed
    public static final double UP = 0.5;
    public static final double DOWN = 0.0;

    public ReverseRamp(Servo s ) {
        this.flipper = s;
    }

    public void raise() {
        flipper.setPosition(UP);
    }

    public void lower() {
        flipper.setPosition(DOWN);
    }
}