package edu.tstc.autoshop.service;

/**
 * Our own kind of error for a repair order that breaks a business rule,
 * for example a blank summary or a priority that isn't LOW, MEDIUM, or HIGH.
 *
 * It "extends RuntimeException", so it works like Java's built-in errors:
 * when we throw it, Java stops what it was doing and jumps to the nearest
 * catch block that handles it.
 *
 * Why make our own? The name tells you exactly what went wrong
 * ("this repair order is invalid"), and the controller can catch
 * just this error without catching unrelated ones by accident.
 */
public class InvalidRepairOrderException extends RuntimeException {

    // The message is the friendly text we show the user,
    // for example "Summary can't be blank."
    public InvalidRepairOrderException(String message) {
        super(message);
    }
}
