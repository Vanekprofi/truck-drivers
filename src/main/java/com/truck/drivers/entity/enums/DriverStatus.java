package com.truck.drivers.entity.enums;

/**
 * Статусы водителя в системе.
 * Соответствует ENUM типу Driver_statuses в БД.
 */
public enum DriverStatus {
    СВОБОДЕН("Свободен"),
    В_ОТПУСКЕ("В отпуске"),
    В_РЕЙСЕ("В рейсе"),
    НА_БОЛЬНИЧНОМ("На больничном");
    
    private final String displayName;
    
    DriverStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public static DriverStatus fromString(String value) {
        for (DriverStatus status : values()) {
            if (status.displayName.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Неизвестный статус: " + value);
    }
}