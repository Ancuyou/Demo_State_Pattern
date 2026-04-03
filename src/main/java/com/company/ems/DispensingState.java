package com.company.ems;

public class DispensingState implements MachineState {
    @Override
    public boolean onSelect(VendingMachine machine, int slotIndex) {
        return false;
    }

    @Override
    public boolean onPayment(VendingMachine machine, double amount) {
        return false;
    }

    @Override
    public Product onDispense(VendingMachine machine) {
        ProductSlot slot = machine.getSelectedSlot();
        if (slot == null) {
            machine.setState(new ReadyState());
            return null;
        }

        if (machine.getCashBalance() < slot.getPrice()) {
            machine.setState(new ProcessingPaymentState());
            return null;
        }

        Product product = slot.dispense();
        if (product == null) {
            machine.setState(new OutOfStockState());
            machine.clearCash();
            machine.setSelectedSlot(null);
            return null;
        }

        machine.clearCash();
        machine.setSelectedSlot(null);
        machine.setState(machine.hasAvailableProducts() ? new ReadyState() : new OutOfStockState());
        return product;
    }

    @Override
    public String getName() {
        return "DISPENSING";
    }
}

