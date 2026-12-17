package com.aphdyx.orbia.powers;

import java.util.Objects;

public record Power(
        String id,
        PowerCategory category
) {

    public Power {
        Objects.requireNonNull(id, "Power ID cannot be null");

        Objects.requireNonNull(category, "Power category cannot be null");

        if (id.isBlank()) {
            throw new IllegalArgumentException("Power ID cannot be empty");
        }
    }

    public String getTranslationKey() {
        return "power.orbia." + id;
    }

    public String getDescriptionTranslationKey() {
        return "power.orbia." + id + ".description";
    }
}