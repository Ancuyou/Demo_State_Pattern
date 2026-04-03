package com.company.ems;

public class ProcessingPaymentState implements MachineState {
    @Override
    public boolean onSelect(VendingMachine machine, int slotIndex) {
        return false;
    }

    @Override
    public boolean onPayment(VendingMachine machine, double amount) {
        if (amount <= 0) {
            return false;
        }
        if (machine.getSelectedSlot() == null) {
            return false;
        }

        machine.addCash(amount);
        if (machine.getCashBalance() >= machine.getSelectedSlot().getPrice()) {
            machine.setState(new DispensingState());
        }
        return true;
    }

    @Override
    public Product onDispense(VendingMachine machine) {
        if (machine.getSelectedSlot() == null) {
            return null;
        }
        if (machine.getCashBalance() >= machine.getSelectedSlot().getPrice()) {
            machine.setState(new DispensingState());
            return machine.getCurrentState().onDispense(machine);
        }
        return null;
    }

    @Override
    public String getName() {
        return "PROCESSING_PAYMENT";
    }
}

