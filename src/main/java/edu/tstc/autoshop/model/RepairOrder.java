package edu.tstc.autoshop.model;

import edu.tstc.autoshop.service.InvalidRepairOrderException;

/**
 * One visit to the shop: a customer brings a vehicle in for work.
 *
 * The big idea here is HAS-A (composition): a RepairOrder HAS a
 * Customer and HAS a Vehicle. Instead of copying the customer's
 * name or the car's model into here, we simply hold on to the
 * whole Customer object and the whole Vehicle object.
 */
public class RepairOrder {

    // These two fields are OTHER objects, not just text.
    private Customer customer;
    private Vehicle vehicle;
    // A simple word for where the order stands: "Open", "In Progress", "Done".
    private String status;
    // How urgent the job is: "LOW", "MEDIUM", or "HIGH".
    private String priority;
    // What needs doing, in plain words, for example: "Oil change and tire rotation".
    private String summary;

    // Constructor: a repair order needs a customer, a vehicle, a status,
    // and a priority.
    public RepairOrder(Customer customer, Vehicle vehicle, String status, String priority) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.status = status;
        // Go through the setter so the priority gets checked here too.
        setPriority(priority);
    }

    // --- Getters and setters ---

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    // Only "LOW", "MEDIUM", or "HIGH" are allowed. Anything else stops here
    // with an error, so a bad priority never gets stored.
    public void setPriority(String priority) {
        if (!"LOW".equals(priority) && !"MEDIUM".equals(priority) && !"HIGH".equals(priority)) {
            throw new InvalidRepairOrderException(
                    "Priority must be LOW, MEDIUM, or HIGH, but was: " + priority);
        }
        this.priority = priority;
    }

    public String getSummary() {
        return summary;
    }

    // The summary can't be missing (null) or empty/only spaces (blank).
    public void setSummary(String summary) {
        if (summary == null) {
            throw new InvalidRepairOrderException("Summary is required.");
        }
        if (summary.isBlank()) {
            throw new InvalidRepairOrderException("Summary can't be blank.");
        }
        this.summary = summary;
    }

    // Returns true only when the priority is "HIGH".
    // "LOW" or "MEDIUM" returns false.
    public boolean isUrgent() {
        // For text (Strings) we compare with .equals(), not ==.
        // Writing "HIGH" first means this still works if priority is null.
        if ("HIGH".equals(priority)) {
            return true;
        }
        return false;
    }

    // Describes the whole order in one line by reusing the display
    // methods from Customer and Vehicle. For example:
    // "Maria Lopez (555-1234) - Toyota Corolla [ABC-123] - Open"
    public String getDisplayName() {
        return customer.getDisplayName()
                + " - " + vehicle.getDisplayName()
                + " - " + status;
    }
}
