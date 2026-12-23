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

    private KeyBindings() {
    }

    public static final KeyMapping ABILITY_MODE =
            new KeyMapping(
                    "key.orbia.ability_mode",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_Z,
                    "key.categories.orbia"
            );

    private static final int[] DEFAULT_ABILITY_KEYS = {
            GLFW.GLFW_KEY_1,
            GLFW.GLFW_KEY_2,
            GLFW.GLFW_KEY_3,
            GLFW.GLFW_KEY_4,
            GLFW.GLFW_KEY_5,
            GLFW.GLFW_KEY_6,
            GLFW.GLFW_KEY_7,
            GLFW.GLFW_KEY_8,
            GLFW.GLFW_KEY_9
    };

    public static final KeyMapping[] ABILITY_SLOTS =
            new KeyMapping[9];

    static {
        for (int i = 0; i < ABILITY_SLOTS.length; i++) {

            ABILITY_SLOTS[i] = new KeyMapping(
                    "key.orbia.ability_" + (i + 1),
                    AbilityKeyConflictContexts.ABILITY_MODE,
                    InputConstants.Type.KEYSYM,
                    DEFAULT_ABILITY_KEYS[i],
                    "key.categories.orbia"
            );
        }
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {

        event.register(ABILITY_MODE);

        for (KeyMapping mapping : ABILITY_SLOTS) {
            event.register(mapping);
        }
    }
}
