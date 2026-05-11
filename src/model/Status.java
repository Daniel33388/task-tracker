package model;

import exception.InvalidCommandException;

public enum Status {
    PENDING, IN_PROGRESS, DONE;

    public static Status fromCliString(String s) {
        return switch (s.toLowerCase()) {
            case "pending"     -> PENDING;
            case "in-progress" -> IN_PROGRESS;
            case "done"        -> DONE;
            default -> throw new InvalidCommandException(
                "Invalid filter '" + s + "'. Valid values: pending, in-progress, done."
            );
        };
    }

    public String display() {
        return switch (this) {
            case PENDING     -> "PENDING";
            case IN_PROGRESS -> "IN_PROGRESS";
            case DONE        -> "DONE";
        };
    }
}
