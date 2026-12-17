package com.aphdyx.orbia.powers;

public enum PowerCategory {
    LIFE("life"),
    DEATH("death"),
    ENERGY("energy"),
    NATURE("nature"),
    HEAT("heat"),
    COLD("cold"),
    TIME("time"),
    REALITY("reality"),
    STABILITY("stability"),
    CHAOS("chaos");

    private final String id;

    PowerCategory(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getTranslationKey() {
        return "category.orbia." + id;
    }

    public String getOrbItemId() {
        return "orb_of_" + id;
    }
}