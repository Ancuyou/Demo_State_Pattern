package com.company.ems;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    private final List<ProductSlot> slots;
    private double cashBalance;
    private ProductSlot selectedSlot;
    private MachineState currentState;

    public VendingMachine(List<ProductSlot> slots) {
        if (slots == null || slots.isEmpty()) {
            throw new IllegalArgumentException("slots must not be empty");
        }
        this.slots = new ArrayList<>(slots);
        this.currentState = hasAvailableProducts() ? new ReadyState() : new OutOfStockState();
    }

    public boolean selectProduct(int slotIndex) {
        return currentState.onSelect(this, slotIndex);
    }

    public void insertCash(double amount) {
        currentState.onPayment(this, amount);
    }

    public Product dispenseProduct(int slotIndex) {
        if (selectedSlot == null || getSlot(slotIndex) != selectedSlot) {
            boolean selected = selectProduct(slotIndex);
            if (!selected) {
                return null;
            }
        }
        return currentState.onDispense(this);
    }

    public void setState(MachineState currentState) {
        this.currentState = currentState;
    }

    MachineState getCurrentState() {
        return currentState;
    }

    ProductSlot getSelectedSlot() {
        return selectedSlot;
    }

    void setSelectedSlot(ProductSlot selectedSlot) {
        this.selectedSlot = selectedSlot;
    }

    ProductSlot getSlot(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= slots.size()) {
            return null;
        }
        return slots.get(slotIndex);
    }

    void addCash(double amount) {
        cashBalance += amount;
    }

    void clearCash() {
        cashBalance = 0;
    }

    double getCashBalance() {
        return cashBalance;
    }

    boolean hasAvailableProducts() {
        for (ProductSlot slot : slots) {
            if (slot.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    public String getCurrentStateName() {
        return currentState.getName();
    }

    public List<ProductSlot> getSlots() {
        return List.copyOf(slots);
    }
}

