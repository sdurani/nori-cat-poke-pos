package com.noricatpoke.enumerations;

public enum SideType {
    MISO_SOUP("Miso Soup"),
    GYOZA("Gyoza");

    private final String displayName;

    SideType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
