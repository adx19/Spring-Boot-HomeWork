package org.example.reestaurantorderingsystem;

import org.springframework.stereotype.Component;

@Component
public class BillingSystem {
    public void generateBill(){
        System.out.println("Bill generated");
    }
}
