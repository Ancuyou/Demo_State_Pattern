package com.company.ems;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VendingMachineTest {

    @Test
    void shouldDispenseProductWhenEnoughCash() {
        VendingMachine machine = new VendingMachine(List.of(
                new ProductSlot(new Product("Coke", 1.50), 2)
        ));

        assertTrue(machine.selectProduct(0));
        machine.insertCash(1.00);
        machine.insertCash(0.50);

        Product product = machine.dispenseProduct(0);

        assertNotNull(product);
        assertEquals("Coke", product.getName());
        assertEquals(1, machine.getSlots().get(0).getQuantity());
        assertEquals("READY", machine.getCurrentStateName());
    }

    @Test
    void shouldNotDispenseWhenInsufficientFunds() {
        VendingMachine machine = new VendingMachine(List.of(
                new ProductSlot(new Product("Water", 1.00), 1)
        ));

        assertTrue(machine.selectProduct(0));
        machine.insertCash(0.50);

        Product product = machine.dispenseProduct(0);

        assertNull(product);
        assertEquals(1, machine.getSlots().get(0).getQuantity());
        assertEquals("PROCESSING_PAYMENT", machine.getCurrentStateName());
    }

    @Test
    void shouldEnterOutOfStockWhenEmptyFromStart() {
        VendingMachine machine = new VendingMachine(List.of(
                new ProductSlot(new Product("Juice", 2.00), 0)
        ));

        assertEquals("OUT_OF_STOCK", machine.getCurrentStateName());
        assertFalse(machine.selectProduct(0));
    }

    @Test
    void shouldSwitchToOutOfStockAfterLastItemDispensed() {
        VendingMachine machine = new VendingMachine(List.of(
                new ProductSlot(new Product("Snack", 1.25), 1)
        ));

        assertTrue(machine.selectProduct(0));
        machine.insertCash(1.25);

        Product product = machine.dispenseProduct(0);

        assertNotNull(product);
        assertEquals("OUT_OF_STOCK", machine.getCurrentStateName());
        assertFalse(machine.selectProduct(0));
    }
}

