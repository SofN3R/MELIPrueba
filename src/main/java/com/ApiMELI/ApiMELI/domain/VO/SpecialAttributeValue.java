package com.ApiMELI.ApiMELI.domain.VO;

public final class SpecialAttributeValue {
    private final String displayName;
    private final String value;

    public SpecialAttributeValue(String displayName, String value) {
        this.displayName = displayName;
        this.value = value;
    }
    public String getDisplayName() { return displayName; }
    public String getValue() { return value; }
}
