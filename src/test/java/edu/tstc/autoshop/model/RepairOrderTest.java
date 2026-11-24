package edu.tstc.autoshop.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.tstc.autoshop.service.InvalidRepairOrderException;

/**
 * Automatic checks for RepairOrder.
 *
 * Each method marked @Test builds a small order, calls isUrgent(),
 * and checks the answer. Run them all with:  ./mvnw test
 */
public class RepairOrderTest {

    @Test
    public void highPriorityOrderIsUrgent() {
        Customer customer = new Customer("Maria Lopez", "555-1234");
        Vehicle vehicle = new Vehicle("Toyota", "Corolla", "ABC-123");
        RepairOrder order = new RepairOrder(customer, vehicle, "Open", "HIGH");

        assertTrue(order.isUrgent());
    }

    @Test
    public void lowPriorityOrderIsNotUrgent() {
        Customer customer = new Customer("John Smith", "555-5678");
        Vehicle vehicle = new Vehicle("Honda", "Civic", "XYZ-789");
        RepairOrder order = new RepairOrder(customer, vehicle, "Open", "LOW");

        assertFalse(order.isUrgent());
    }

    // A blank summary must be stopped with OUR error, not saved.
    // assertThrows passes only if the code inside () -> { ... } throws
    // an InvalidRepairOrderException.
    @Test
    public void blankSummaryIsRejected() {
        Customer customer = new Customer("Maria Lopez", "555-1234");
        Vehicle vehicle = new Vehicle("Toyota", "Corolla", "ABC-123");
        RepairOrder order = new RepairOrder(customer, vehicle, "Open", "LOW");

        assertThrows(InvalidRepairOrderException.class, () -> {
            order.setSummary("   ");
        });
    }
}
