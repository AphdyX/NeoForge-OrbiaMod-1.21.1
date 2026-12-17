package com.aphdyx.orbia.powers;

import java.util.List;

public final class PowerSelection {

    private PowerSelection() {
    }

    public enum SelectionResult {
        VALID,
        INVALID_COUNT,
        INVALID_POWER,
        DUPLICATE_POWER,
        SAME_CATEGORY
    }

    // Check whether a player can add another power
    public static boolean canAddPower(
            List<Power> currentPowers, Power newPower
    ) {
        if (currentPowers == null || newPower == null ) {
            return false;
        }

        if (currentPowers.size() >= 2) {
            return false;
        }

        if (!isValidFinalSelection(currentPowers)) {
            return false;
        }

        for (Power current : currentPowers) {

            if (current == null) {
                return false;
            }

            if (current.id().equals(newPower.id())) {
                return false;
            }

            if (current.category() == newPower.category()) {
                return false;
            }
        }

        return true;
    }

    //Validate the final selection
    public static boolean isValidFinalSelection(List<Power> powers) {
        return validate(powers) == SelectionResult.VALID;
    }

    // Detailed validation
    public static SelectionResult validate(
            List<Power> powers
    ) {

        if (powers == null) {
            return SelectionResult.INVALID_POWER;
        }

        //Zero powers is allowed
        if (powers.isEmpty()) {
            return SelectionResult.VALID;
        }

        // Only zero or exactly two powers are allowed
        if (powers.size() != 2) {
            return SelectionResult.INVALID_COUNT;
        }

        Power first = powers.get(0);
        Power second = powers.get(1);

        if (first == null || second == null) {
            return SelectionResult.INVALID_POWER;
        }

        if (first.id().equals(second.id())) {
            return SelectionResult.DUPLICATE_POWER;
        }

        if (first.category() == second.category()) {
            return SelectionResult.SAME_CATEGORY;
        }

        return SelectionResult.VALID;
    }
}
