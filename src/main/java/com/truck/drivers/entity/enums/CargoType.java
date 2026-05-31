package com.truck.drivers.entity.enums;

public enum CargoType {
    ХРУПКИЙ("Хрупкий"),
    ТВЕРДЫЙ("Твердый"),
    ОПАСНЫЙ("Опасный"),
    СКОРОПОРТЯЩИЕСЯ("Скоропортящиеся");
    
    private final String displayName;
    CargoType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
    public static CargoType fromString(String value) {
        for (CargoType t : values()) if (t.displayName.equals(value)) return t;
        throw new IllegalArgumentException("Неизвестный тип: " + value);
    }
}