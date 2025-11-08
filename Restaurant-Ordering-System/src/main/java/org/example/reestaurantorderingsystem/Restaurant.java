package org.example.reestaurantorderingsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Restaurant {
    @Autowired
    private Waiter waiter;
    @Autowired
    private Chef gordon;
    @Autowired
    private BillingSystem bill;

    public void enter(){
        waiter.takeorder();
        gordon.createorder();
        bill.generateBill();
    }
}
