package com.aphdyx.orbia.player.stamina;

public class StaminaData {

    private double stamina;
    private double maxStamina;

    private int ticksSinceLastUse;

    private static final double DEFAULT_MAX_STAMINA = 200.0;
    private static final double BASE_REGENERATION = 5.0;
    private static final double MAX_REGENERATION = 20.0;
    private static final double REGENERATION_STEP = 5.0;

    private static final int TICKS_PER_SECOND = 20;

    public StaminaData() {
        this.maxStamina = DEFAULT_MAX_STAMINA;
        this.stamina = maxStamina;
        this.ticksSinceLastUse = 0;
    }

    public boolean consume(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (stamina < amount) {
            return false;
        }

        stamina -= amount;

        ticksSinceLastUse = 0;

        return true;
    }

    public void tick() {
        if (stamina >= maxStamina) {
            stamina = maxStamina;
            return;
        }

        ticksSinceLastUse++;

        int elapsedSeconds = (ticksSinceLastUse - 1) / TICKS_PER_SECOND;

        double regenerationRate = Math.min(BASE_REGENERATION + elapsedSeconds * REGENERATION_STEP, MAX_REGENERATION);

        double regenerationPerTick = regenerationRate / TICKS_PER_SECOND;

        stamina = Math.min(stamina + regenerationPerTick, maxStamina);
    }

    public double getStamina() {
        return stamina;
    }

    public double getMaxStamina() {
        return maxStamina;
    }

    public double getStaminaPercentage() {
        return stamina / maxStamina;
    }

    public boolean hasEnoughStamina(double amount) {
        return stamina >= amount;
    }

    public void setMaxStamina(double maxStamina) {

        if (maxStamina <= 0) {
            return;
        }

        this.maxStamina = maxStamina;
        this.stamina = Math.min(stamina, maxStamina);
    }

    public void restoreFullStamina() {
        stamina = maxStamina;
    }

    public void setStamina(double stamina) {
        this.stamina = Math.max(0, Math.min(stamina, maxStamina));
    }
}
