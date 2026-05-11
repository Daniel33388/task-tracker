package model;

import exception.InvalidCommandException;

public enum Priority {
    ALTA, MEDIA, BAJA;

    public static Priority fromString(String s) {
        try {
            return Priority.valueOf(s.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidCommandException(
                "Invalid priority '" + s + "'. Valid values: ALTA, MEDIA, BAJA."
            );
        }
    }
}
