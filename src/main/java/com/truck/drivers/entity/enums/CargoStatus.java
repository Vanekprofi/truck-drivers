package com.truck.drivers.entity.enums;

public enum CargoStatus {
    ДОСТАВЛЕН("Доставлен"),
    НЕ_ДОСТАВЛЕН("Не доставлен"),
    В_ПУТИ("В пути");
    
    private final String displayName;
    CargoStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
    public static CargoStatus fromString(String value) {
        for (CargoStatus s : values()) if (s.displayName.equals(value)) return s;
        throw new IllegalArgumentException("Неизвестный статус: " + value);
    }
}