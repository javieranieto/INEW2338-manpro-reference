package edu.tstc.autoshop.web;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.tstc.autoshop.model.Customer;
import edu.tstc.autoshop.model.RepairOrder;
import edu.tstc.autoshop.model.Vehicle;

/**
 * Lets the web page create repair orders and see the list of them.
 *
 * We don't have a database yet, so new orders are kept in a simple list
 * in memory. That means the list starts empty every time the app starts,
 * and everything in it is lost when you stop the app.
 */
@RestController
public class RepairOrderController {

    // The "saved" repair orders. Spring makes only one RepairOrderController,
    // so every request shares this same list.
    private ArrayList<RepairOrder> repairOrders = new ArrayList<>();

    // When someone visits http://localhost:8080/api/repair-orders,
    // send back every saved order as JSON.
    @GetMapping("/api/repair-orders")
    public ArrayList<RepairOrder> getRepairOrders() {
        return repairOrders;
    }

    // The form on the page sends a summary and a priority here.
    // We build a new order for our sample customer and vehicle,
    // then add it to the list.
    @PostMapping("/api/repair-orders")
    public RepairOrder createRepairOrder(@RequestParam String summary, @RequestParam String priority) {
        // The same sample customer and vehicle every time, for now.
        Customer customer = new Customer("Maria Lopez", "555-1234");
        Vehicle vehicle = new Vehicle("Toyota", "Corolla", "ABC-123");

        // The constructor sends the priority through setPriority(),
        // and then setSummary() checks the summary. If either one is bad,
        // it throws an IllegalArgumentException and we stop right there,
        // so the line that adds the order to the list never runs.
        // (No error handling yet, on purpose.)
        RepairOrder order = new RepairOrder(customer, vehicle, "Open", priority);
        order.setSummary(summary);

        repairOrders.add(order);
        return order;
    }
}
