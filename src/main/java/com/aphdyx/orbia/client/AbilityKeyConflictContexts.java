package com.aphdyx.orbia.client;

import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.client.settings.IKeyConflictContext;

public final class AbilityKeyConflictContexts {

    private AbilityKeyConflictContexts() {
    }

    public static final IKeyConflictContext NORMAL_GAME =
            new IKeyConflictContext() {

                @Override
                public boolean isActive() {
                    Minecraft minecraft = Minecraft.getInstance();

                    return minecraft.player != null
                            && minecraft.screen == null
                            && !AbilityModeManager.isActive();
                }

                @Override
                public boolean conflicts(IKeyConflictContext other) {
                    return other == this;
                }
            };

    public static final IKeyConflictContext ABILITY_MODE =
            new IKeyConflictContext() {

                @Override
                public boolean isActive() {
                    Minecraft minecraft = Minecraft.getInstance();

                    return minecraft.player != null
                            && minecraft.screen == null
                            && AbilityModeManager.isActive();
                }

                @Override
                public boolean conflicts(IKeyConflictContext other) {
                    return other == this;
                }
            };
}