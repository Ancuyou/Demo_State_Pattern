package com.company.ems;

public interface MachineState {
    boolean onSelect(VendingMachine machine, int slotIndex);

    boolean onPayment(VendingMachine machine, double amount);

    Product onDispense(VendingMachine machine);

    String getName();
}

