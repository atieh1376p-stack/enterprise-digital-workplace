package ir.fava.enterprisedigitalworkplace.security.log.enums;

import java.util.Arrays;

public enum LogType {
    LOGIN("LOGIN"),
    LOGOUT("LOGOUT"),
    SESSION_EXPIRE("SESSION_EXPIRE"),
    VIOLATION_OF_VALIDATION("VIOLATION_OF_VALIDATION"),
    VIOLATION_OF_ACCESS("VIOLATION_OF_ACCESS"),
    SENSITIVE_OPERATION("SENSITIVE_OPERATION"),
    INSENSITIVE_OPERATION("INSENSITIVE_OPERATION"),
    ATTACK("ATTACK");

    private String value;

    LogType(String value) {
        this.value = value;
    }

    public static LogType fromValue(String value) {
        for (LogType category : values()) {
            if (category.value.equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException(
                "Unknown enum type " + value + ", Allowed values are " + Arrays.toString(values()));
    }

    public String getValue() {
        return value;
    }

    public String getFaName() {
        if (this.equals(LogType.LOGIN))
            return "ورود";
        if (this.equals(LogType.LOGOUT))
            return "خروج";
        if (this.equals(LogType.SESSION_EXPIRE))
            return "اتمام نشست";
        if (this.equals(LogType.VIOLATION_OF_VALIDATION))
            return "نقض اعتبارسنجی";
        if (this.equals(LogType.VIOLATION_OF_ACCESS))
            return "دسترسی غیر مجاز";
        if (this.equals(LogType.SENSITIVE_OPERATION))
            return "عملیات حساس";
        if (this.equals(LogType.INSENSITIVE_OPERATION))
            return "عملایت غیرحساس";
        if (this.equals(LogType.ATTACK))
            return "عملیات مخرب";
        return null;
    }
}
