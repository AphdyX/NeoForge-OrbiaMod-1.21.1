package com.aphdyx.orbia.client.hud;

import com.aphdyx.orbia.Orbia;
import com.aphdyx.orbia.client.ClientStamina;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import com.aphdyx.orbia.client.AbilityModeManager;

@EventBusSubscriber(
        modid = Orbia.MOD_ID,
        value = Dist.CLIENT,
        bus = EventBusSubscriber.Bus.MOD
)
public final class StaminaHUD {

    private StaminaHUD() {
    }

    /**
     * Enregistre notre couche graphique dans le HUD Minecraft.
     */
    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {

        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(
                        Orbia.MOD_ID,
                        "stamina_hud"
                ),
                StaminaHUD::render
        );
    }

    /**
     * Dessine notre interface de stamina.
     */
    private static void render(
            GuiGraphics guiGraphics,
            net.minecraft.client.DeltaTracker deltaTracker
    ) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.options.hideGui) {
            return;
        }

        if (!AbilityModeManager.isActive()) {
            return;
        }

        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();

        int x = screenWidth / 2 - 91;
        int y = screenHeight - 60;

        // Valeurs temporaires
        double stamina = ClientStamina.getData().getStamina();
        double maxStamina = ClientStamina.getData().getMaxStamina();

        // Texte de stamina
        guiGraphics.drawString(
                minecraft.font,
                "STM: " + (int) stamina + "/" + (int) maxStamina,
                x,
                y - 12,
                0xFFFFFF,
                true
        );

        // Calcul des segments
        int filledSegments = (int) Math.ceil(
                stamina / maxStamina * 10
        );

        // Barre de stamina
        for (int i = 0; i < 10; i++) {

            int segmentX = x + (i * 9);

            int color = i < filledSegments
                    ? 0xFF55AAFF
                    : 0xFF555555;

            guiGraphics.fill(
                    segmentX,
                    y,
                    segmentX + 7,
                    y + 6,
                    color
            );
        }
    }
}
