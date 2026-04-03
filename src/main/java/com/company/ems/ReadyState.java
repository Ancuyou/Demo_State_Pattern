package com.company.ems;

public class ReadyState implements MachineState {
    @Override
    public boolean onSelect(VendingMachine machine, int slotIndex) {
        ProductSlot slot = machine.getSlot(slotIndex);
        if (slot == null) {
            return false;
        }
        if (!slot.isAvailable()) {
            machine.setSelectedSlot(null);
            machine.setState(new OutOfStockState());
            return false;
        }

        machine.setSelectedSlot(slot);
        machine.setState(new ProcessingPaymentState());
        return true;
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
        return "READY";
    }
}

