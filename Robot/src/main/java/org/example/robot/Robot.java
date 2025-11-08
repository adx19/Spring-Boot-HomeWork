package org.example.robot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Robot {
    @Autowired
    private Sensor sensor;
    @Autowired
    private Motor motor;
    @Autowired
    private AIChip aiChip;

    public void on(){
        sensor.starting();
        motor.rotate();
        aiChip.activate();

        System.out.println("Robot is working");
    }
}
