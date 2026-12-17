package com.aphdyx.orbia.client;

import com.aphdyx.orbia.Orbia;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(
        modid = Orbia.MOD_ID,
        value = Dist.CLIENT,
        bus = EventBusSubscriber.Bus.MOD
)
public final class KeyBindings {

    private KeyBindings() {}

    public static final KeyMapping ABILITY_MODE =
            new KeyMapping(
                    "key.orbia.ability_mode",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_Z,
                    "key.categories.orbia"
            );

    public static final KeyMapping TEST_STAMINA =
            new KeyMapping(
                    "key.orbia.test_stamina",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_K,
                    "key.categories.orbia"
            );

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(ABILITY_MODE);
        event.register(TEST_STAMINA);
    }
}
