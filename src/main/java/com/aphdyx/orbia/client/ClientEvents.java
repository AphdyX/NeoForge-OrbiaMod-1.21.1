package com.aphdyx.orbia.client;

import com.aphdyx.orbia.Orbia;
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

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            AbilityModeManager.setActive(false);
            return;
        }

        ClientStamina.getData().tick();

        if (minecraft.screen != null) {
            return;
        }

        // Activation du Ability Mode
        while (KeyBindings.ABILITY_MODE.consumeClick()) {
            AbilityModeManager.toggle();
        }

        // Test de consommation : 50 STM
        while (KeyBindings.TEST_STAMINA.consumeClick()) {

            boolean consumed = ClientStamina.getData().consume(50);

            if (consumed) {
                Orbia.LOGGER.info(
                        "Stamina: {} / {}",
                        ClientStamina.getData().getStamina(),
                        ClientStamina.getData().getMaxStamina()
                );
            } else {
                Orbia.LOGGER.info("Not enough stamina!");
            }
        }
    }
}
