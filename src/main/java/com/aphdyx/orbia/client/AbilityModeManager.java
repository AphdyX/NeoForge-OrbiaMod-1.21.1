package com.aphdyx.orbia.client;

public final class AbilityModeManager {

    private static boolean abilityModeActive = false;

    private AbilityModeManager() {
    }

    public static boolean isActive() {
        return abilityModeActive;
    }

    public static void toggle() {
        abilityModeActive = !abilityModeActive;
    }

    public static void setActive(boolean active) {
        abilityModeActive = active;
    }
}
