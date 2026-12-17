package com.aphdyx.orbia.client;

import com.aphdyx.orbia.player.stamina.StaminaData;

public final class ClientStamina {

    private static final StaminaData DATA = new StaminaData();

    private ClientStamina() {}

    public static StaminaData getData() {
        return DATA;
    }
}
