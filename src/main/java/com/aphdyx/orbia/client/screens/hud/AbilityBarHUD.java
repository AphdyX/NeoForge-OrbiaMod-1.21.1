package com.aphdyx.orbia.client.screens.hud;

import com.aphdyx.orbia.Orbia;
import com.aphdyx.orbia.client.AbilityModeManager;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.systems.RenderSystem;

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
public final class AbilityBarHUD {

    private AbilityBarHUD() {
    }

    private static final ResourceLocation ABILITY_BAR_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(
                    Orbia.MOD_ID,
                    "textures/gui/ability_bar.png"
            );

    private static final int BAR_WIDTH = 182;
    private static final int BAR_HEIGHT = 22;

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {

        event.registerAbove(
                VanillaGuiLayers.HOTBAR,
                ResourceLocation.fromNamespaceAndPath(
                        Orbia.MOD_ID,
                        "ability_bar"
                ),
                AbilityBarHUD::render
        );
    }

    private static void render(
            GuiGraphics graphics,
            net.minecraft.client.DeltaTracker deltaTracker
    ) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            return;
        }

        if (minecraft.options.hideGui) {
            return;
        }

        if (!AbilityModeManager.isActive()) {
            return;
        }

        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();

        int x = screenWidth / 2 - BAR_WIDTH / 2;
        int y = screenHeight - BAR_HEIGHT;

        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        graphics.blit(
                ABILITY_BAR_TEXTURE,
                x,
                y,
                0,
                0,
                BAR_WIDTH,
                BAR_HEIGHT,
                BAR_WIDTH,
                BAR_HEIGHT
        );

        RenderSystem.disableBlend();

        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
    }
}
