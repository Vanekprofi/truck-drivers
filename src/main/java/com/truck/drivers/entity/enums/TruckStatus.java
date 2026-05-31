package com.truck.drivers.entity.enums;

public enum TruckStatus {
    В_РЕЙСЕ("В рейсе"),
    НА_РЕМОНТЕ("На ремонте"),
    СВОБОДЕН("Свободен");
    
    private final String displayName;
    
    TruckStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() { return displayName; }
    
    public static TruckStatus fromString(String value) {
        for (TruckStatus status : values()) {
            if (status.displayName.equals(value)) return status;
        }
        throw new IllegalArgumentException("Неизвестный статус: " + value);
    }
}