package com.petworld.util;

public enum UserManagementConstant {

    VERIFIED("VERIFIED"),
    NOT_VERIFIED("NOT_VERIFIED"),
    ACTIVE("ACTIVE"),
    IN_ACTIVE("IN_ACTIVE"),
    SUSPENDED("SUSPENDED");

    private final String value;

    UserManagementConstant(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
