package org.example.smarthomesteup;

import org.springframework.stereotype.Component;

@Component
public class Thermostat {
    public void thermoOn(){
        System.out.println("Thermostat turned on");
    }
}
