package com.company.ems;

import java.util.List;

public class DemoApp {
    public static void main(String[] args) {
        Product coke = new Product("Coke", 1.50);
        Product water = new Product("Water", 1.00);

        VendingMachine machine = new VendingMachine(List.of(
                new ProductSlot(coke, 2),
                new ProductSlot(water, 1)
        ));

        System.out.println("State: " + machine.getCurrentStateName());
        System.out.println("Select slot 0: " + machine.selectProduct(0));
        System.out.println("State: " + machine.getCurrentStateName());

        machine.insertCash(1.00);
        System.out.println("State after 1.00: " + machine.getCurrentStateName());

        machine.insertCash(0.50);
        System.out.println("State after 1.50: " + machine.getCurrentStateName());

        Product dispensed = machine.dispenseProduct(0);
        System.out.println("Dispensed: " + (dispensed != null ? dispensed.getName() : "None"));
        System.out.println("State: " + machine.getCurrentStateName());
    }
}

