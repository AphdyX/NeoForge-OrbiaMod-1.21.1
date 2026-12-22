package com.aphdyx.orbia.client.hud;

import com.aphdyx.orbia.Orbia;
import com.aphdyx.orbia.client.AbilityModeManager;
import com.aphdyx.orbia.client.ClientStamina;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(
        modid = Orbia.MOD_ID,
        value = Dist.CLIENT,
        bus = EventBusSubscriber.Bus.MOD
)
public final class StaminaHUD {

    private StaminaHUD() {
    }

    private static final ResourceLocation STAMINA_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(
                    Orbia.MOD_ID,
                    "textures/gui/stamina_bar.png"
            );

    private static final int TEXTURE_WIDTH = 27;
    private static final int TEXTURE_HEIGHT = 9;

    private static final int ICON_WIDTH = 9;
    private static final int ICON_HEIGHT = 9;

    private static final int ICON_SPACING = 8;
    private static final int ICON_COUNT = 10;

    private static Object trackedPlayer;
    private static double lastStamina = Double.NaN;

    private static long impulseStartNanos = 0L;
    private static int impulseAmplitude = 0;

    private static final long IMPULSE_DURATION = 200_000_000L;

    private static final double MIN_SHAKE_FREQUENCY = 2.0;
    private static final double MAX_SHAKE_FREQUENCY = 12.0;

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {

        event.registerAbove(
                VanillaGuiLayers.ARMOR_LEVEL,
                ResourceLocation.fromNamespaceAndPath(
                        Orbia.MOD_ID,
                        "stamina_bar"
                ),
                StaminaHUD::render
        );
    }

    private static void render(
            GuiGraphics graphics,
            net.minecraft.client.DeltaTracker deltaTracker
    ) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            trackedPlayer = null;
            lastStamina = Double.NaN;
            impulseAmplitude = 0;
            return;
        }

        boolean isCreative = minecraft.player.isCreative();

        boolean canAnimate =
                !isCreative
                        && !minecraft.options.hideGui
                        && AbilityModeManager.isActive();

        double stamina = ClientStamina.getData().getStamina();
        double maxStamina = ClientStamina.getData().getMaxStamina();

        updateConsumptionAnimation(
                minecraft.player,
                stamina,
                canAnimate
        );

        if (minecraft.options.hideGui || isCreative) {
            return;
        }

        if (!AbilityModeManager.isActive()) {
            return;
        }

        if (maxStamina <= 0) {
            return;
        }

        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();

        int startX = screenWidth / 2 - 91;

        boolean hasArmor = minecraft.player.getArmorValue() > 0;

        int startY = hasArmor
                ? screenHeight - 59
                : screenHeight - 49;

        long currentTime = System.nanoTime();

        int globalOffset = getConsumptionOffset(currentTime);

        double staminaPercentage = Math.max(
                0.0,
                Math.min(1.0, stamina / maxStamina)
        );

        double depletion = 1.0 - staminaPercentage;

        double naturalShake = Math.max(
                0.0,
                (depletion - 0.5) / 0.5
        );

        double shakeFrequency = 1.0 + naturalShake * 3.0;

        double staminaPerIcon = maxStamina / ICON_COUNT;

        for (int i = 0; i < ICON_COUNT; i++) {

            double remaining = stamina - (i * staminaPerIcon);

            int textureU;

            if (remaining >= staminaPerIcon) {
                textureU = 0;
            } else if (remaining >= staminaPerIcon / 2.0) {
                textureU = 9;
            } else {
                textureU = 18;
            }

            int iconX = startX + i * ICON_SPACING;

            int individualOffset = getIndividualShakeOffset(
                    currentTime,
                    i,
                    shakeFrequency,
                    naturalShake
            );

            int iconY = startY + globalOffset + individualOffset;

            graphics.blit(
                    STAMINA_TEXTURE,
                    iconX,
                    iconY,
                    (float) textureU,
                    0.0F,
                    ICON_WIDTH,
                    ICON_HEIGHT,
                    TEXTURE_WIDTH,
                    TEXTURE_HEIGHT
            );
        }
    }

    private static void updateConsumptionAnimation(
            Object player,
            double currentStamina,
            boolean canAnimate
    ) {

        if (trackedPlayer != player
                || Double.isNaN(lastStamina)) {

            trackedPlayer = player;
            lastStamina = currentStamina;
            return;
        }

        double staminaLost = lastStamina - currentStamina;

        if (canAnimate && staminaLost > 0.0) {

            if (staminaLost >= 26.0) {
                impulseAmplitude = 2;
            } else {
                impulseAmplitude = 1;
            }

            impulseStartNanos = System.nanoTime();
        }

        lastStamina = currentStamina;
    }

    private static int getConsumptionOffset(long currentTime) {

        if (impulseAmplitude == 0) {
            return 0;
        }

        long elapsed = currentTime - impulseStartNanos;

        if (elapsed >= IMPULSE_DURATION) {
            impulseAmplitude = 0;
            return 0;
        }

        double progress =
                (double) elapsed / IMPULSE_DURATION;

        double oscillation = Math.sin(
                progress * Math.PI * 4.0
        );

        double damping = 1.0 - progress;

        return (int) Math.round(
                oscillation * damping * impulseAmplitude
        );
    }


    private static int getIndividualShakeOffset(
            long currentTime,
            int iconIndex,
            double frequency,
            double intensity
    ) {

        if (intensity <= 0.0) {
            return 0;
        }

        // Récupération du compteur de ticks Minecraft.
        long tick = currentTime / 50_000_000L;

        // Chaque icône possède son propre rythme.
        long interval = Math.max(
                1L,
                Math.round(20.0 / frequency)
        );

        // Décalage entre les icônes.
        long phase = iconIndex * 3L;

        // Tremblement uniquement sur certains ticks.
        if ((tick + phase) % interval != 0) {
            return 0;
        }

        // Déplacement aléatoire limité à un pixel.
        return Math.random() < intensity ? 1 : -1;
    }
}
