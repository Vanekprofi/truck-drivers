package com.truck.drivers.entity.enums;

public enum TripStatus {
    ЗАПЛАНИРОВАН("Запланирован"),
    ВЫПОЛНЯЕТСЯ("Выполняется"),
    ЗАВЕРШЕН("Завершен");
    
    private final String displayName;
    TripStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
    public static TripStatus fromString(String value) {
        for (TripStatus s : values()) if (s.displayName.equals(value)) return s;
        throw new IllegalArgumentException("Неизвестный статус: " + value);
    }
}