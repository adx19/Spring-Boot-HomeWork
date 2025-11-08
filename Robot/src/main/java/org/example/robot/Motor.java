package org.example.robot;

import org.springframework.stereotype.Component;

@Component
public class Motor {
    public void rotate(){
        System.out.println("Motor is rotating");
    }
}
