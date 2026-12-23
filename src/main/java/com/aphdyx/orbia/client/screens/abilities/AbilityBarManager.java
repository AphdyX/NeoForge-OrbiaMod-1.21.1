package com.aphdyx.orbia.client.screens.abilities;

import com.aphdyx.orbia.Orbia;

public final class AbilityBarManager {

    private AbilityBarManager() {
    }

    public static void onAbilitySlotPressed(int slot) {

        if (slot < 0 || slot >= 9) {
            return;
        }

        if (slot == 8) {
            Orbia.LOGGER.info("ULTIMATE pressed!");
            return;
        }

        Orbia.LOGGER.info(
                "Ability slot {} pressed",
                slot + 1
        );
    }
}
