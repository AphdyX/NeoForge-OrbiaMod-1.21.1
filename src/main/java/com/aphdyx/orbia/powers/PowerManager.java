package com.aphdyx.orbia.powers;

import java.util.List;
import java.util.Optional;

public final class PowerManager {

    private PowerManager() {
    }

    // Retrieve a power by its ID
    public static Optional<Power>getPower(String id) {
        return PowerRegistry.get(id);
    }

    //Retrieve all registered powers
    public static List<Power>getAllPowers() {
        return PowerRegistry.getAll();
    }

    //Retrieve all powers from a category
    public static List<Power>getPowersByCategory(PowerCategory category) {
        return PowerRegistry.getByCategory(category);
    }

    //Checks wether two powers can coexist
    public static boolean canCombine(
            String firstPowerId,
            String secondPowerId
    ) {
        Optional<Power> first = PowerRegistry.get(firstPowerId);
        Optional<Power> second = PowerRegistry.get(secondPowerId);

        if (first.isEmpty() || second.isEmpty()) {
            return false;
        }

        return first.get().category() != second.get().category();
    }

    //Get the total number of registered powers
    public static int getTotatlPowerCount() {
        return PowerRegistry.getPowerCount();
    }

    //Get the total number of categories
    public static int getTotalCategoriesCount() {
        return PowerCategory.values().length;
    }
}
