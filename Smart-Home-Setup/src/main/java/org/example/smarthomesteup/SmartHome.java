package org.example.smarthomesteup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SmartHome {
    @Autowired
    private LightSystem ls;

    @Autowired
    private SecuritySystem ss;

    @Autowired
    private Thermostat ts;

    public void turnedOn(){

        ls.lightson();
        ss.secuSystem();
        ts.thermoOn();

        System.out.println("Smart Home successfully setup");

    }

}
