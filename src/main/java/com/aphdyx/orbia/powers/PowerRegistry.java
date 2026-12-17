package com.aphdyx.orbia.powers;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class PowerRegistry {

    private static final Map<String,Power> POWERS = new LinkedHashMap<>();

    static {

        //LIFE
        register("healing",PowerCategory.LIFE);
        register("given_taken",PowerCategory.LIFE);
        register("strength",PowerCategory.LIFE);

        //DEATH
        register("ghost",PowerCategory.DEATH);
        register("blood",PowerCategory.DEATH);
        register("horrors",PowerCategory.DEATH);

        //ENERGY
        register("electricity",PowerCategory.ENERGY);
        register("radiation",PowerCategory.ENERGY);
        register("light",PowerCategory.ENERGY);

        //NATURE
        register("plants",PowerCategory.NATURE);
        register("elements",PowerCategory.NATURE);
        register("venomous",PowerCategory.NATURE);

        //HEAT
        register("fire",PowerCategory.HEAT);
        register("lava",PowerCategory.HEAT);
        register("cinder",PowerCategory.HEAT);

        //COLD
        register("ice",PowerCategory.COLD);
        register("water",PowerCategory.COLD);
        register("brume",PowerCategory.COLD);

        //TIME
        register("super_speed",PowerCategory.TIME);
        register("timeskip",PowerCategory.TIME);
        register("chronology",PowerCategory.TIME);

        //REALITY
        register("telepathy",PowerCategory.REALITY);
        register("cosmos",PowerCategory.REALITY);
        register("materialisation",PowerCategory.REALITY);

        //STABILITY
        register("resistance",PowerCategory.STABILITY);
        register("material_state",PowerCategory.STABILITY);
        register("rocks",PowerCategory.STABILITY);

        //CHAOS
        register("explosion",PowerCategory.CHAOS);
        register("wither",PowerCategory.CHAOS);
        register("acid",PowerCategory.CHAOS);
    }

    private PowerRegistry() {
    }

    private static void register(
            String id,
            PowerCategory category
    ) {
        Power power = new Power(id, category);

        if (POWERS.putIfAbsent(id, power) != null) {
            throw new IllegalStateException("Duplicate power ID: " + id
            );
        }
    }

    public static Optional<Power> get(String id) {
        return Optional.ofNullable(POWERS.get(id));
    }

    public static List<Power> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(POWERS.values())
        );
    }

    public static List<Power> getByCategory(
            PowerCategory category
    ) {
        return POWERS.values().stream().filter(power -> power.category() == category).toList();
    }

    public static boolean exists(String id) {
        return POWERS.containsKey(id);
    }

    public static int getPowerCount() {
        return POWERS.size();
    }
}
