package com.company.ems;

public class OutOfStockState implements MachineState {
    @Override
    public boolean onSelect(VendingMachine machine, int slotIndex) {
        if (machine.hasAvailableProducts()) {
            machine.setState(new ReadyState());
            return machine.selectProduct(slotIndex);
        }
        return false;
    }

    @Override
    public boolean onPayment(VendingMachine machine, double amount) {
        return false;
    }

    @Override
    public Product onDispense(VendingMachine machine) {
        return null;
    }

    @Override
    public String getName() {
        return "OUT_OF_STOCK";
    }
}

