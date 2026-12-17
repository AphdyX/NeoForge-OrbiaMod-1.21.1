package com.aphdyx.orbia.player.stamina;

public final class StaminaManager {
    private StaminaManager() {

    }

    public static boolean canConsume(StaminaData data, double amount) {
        return data != null && data.hasEnoughStamina(amount);
    }

    public static boolean consume(StaminaData data, double amount) {
        if (data == null) {
            return false;
        }

        return data.consume(amount);
    }

    public static void tick(StaminaData data) {
        if (data != null) {
            data.tick();
        }
    }

    public static double getCurrentStamina(StaminaData data) {
        return data == null ? 0 : data.getStamina();
    }

    public static double getMaxStamina(StaminaData data) {
        return data == null ? 0 : data.getMaxStamina();
    }

    public static double getPercentage(StaminaData data) {
        return data == null ? 0 : data.getStaminaPercentage();
    }

    public static void restore(StaminaData data) {
        if (data != null) {
            data.restoreFullStamina();
        }
    }
}