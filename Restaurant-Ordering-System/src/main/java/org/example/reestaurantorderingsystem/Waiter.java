package org.example.reestaurantorderingsystem;

import org.springframework.stereotype.Component;

@Component
public class Waiter {
    public void takeorder(){
        System.out.println("Waiter takes order");
    }
}
