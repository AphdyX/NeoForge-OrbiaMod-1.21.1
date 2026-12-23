package com.aphdyx.orbia.client;

import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

import com.aphdyx.orbia.Orbia;
import com.aphdyx.orbia.client.screens.abilities.AbilityBarManager;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(
        modid = Orbia.MOD_ID,
        value = Dist.CLIENT
)
public class ClientEvents {

    private static boolean hotbarContextsConfigured = false;


    @SubscribeEvent
    public static void onRenderGuiLayer(RenderGuiLayerEvent.Pre event) {

        if (!AbilityModeManager.isActive()) {
            return;
        }

        if (event.getName().equals(VanillaGuiLayers.HOTBAR)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            AbilityModeManager.setActive(false);
            return;
        }

        if (!hotbarContextsConfigured) {

            for (KeyMapping mapping : minecraft.options.keyHotbarSlots) {
                mapping.setKeyConflictContext(
                        AbilityKeyConflictContexts.NORMAL_GAME
                );
            }

            KeyMapping.resetMapping();

            hotbarContextsConfigured = true;
        }

        if (!minecraft.isPaused()) {
            ClientStamina.getData().tick();
        }

        if (minecraft.screen != null) {
            return;
        }

        while (KeyBindings.ABILITY_MODE.consumeClick()) {
            AbilityModeManager.toggle();

            Orbia.LOGGER.info(
                    "Ability Mode: {}",
                    AbilityModeManager.isActive()
            );
        }

        if (AbilityModeManager.isActive()) {

            for (int i = 0; i < KeyBindings.ABILITY_SLOTS.length; i++) {

                while (KeyBindings.ABILITY_SLOTS[i].consumeClick()) {
                    AbilityBarManager.onAbilitySlotPressed(i);
                }
            }
        }
    }
}
