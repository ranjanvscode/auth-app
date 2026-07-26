package com.submodule.auth.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Gender {
    MALE,
    FEMALE,
    OTHER,
    NOT_SPECIFIED;

    @JsonCreator
    public static Gender fromString(String value) {
        if (value == null) return null;
        for (Gender gender : Gender.values()) {
            if (gender.name().equalsIgnoreCase(value.trim())) {
                return gender;
            }
        }
        throw new IllegalArgumentException("Unknown gender: " + value);
    }
}
