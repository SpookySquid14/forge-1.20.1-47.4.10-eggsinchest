package net.squidartcreates.iceandfireeggsinchests.config;

import net.minecraftforge.common.ForgeConfigSpec;
import oshi.util.tuples.Pair;

public class EggsInChestConfigCommon {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.ConfigValue<Boolean> PUT_EGGS_IN_MALE_CHESTS;
    public static final ForgeConfigSpec.ConfigValue<Double> MALE_CHEST_EGG_CHANCE;

    static {
        BUILDER.push("Male_Fire_Chests");
        BUILDER.comment("Whether or not eggs can be found in the chests of male dragons.");
        PUT_EGGS_IN_MALE_CHESTS = BUILDER.worldRestart().define("Eggs In Male Fire Caves", true);
        BUILDER.pop();

        BUILDER.push("Male Fire Chance");
        BUILDER.comment("The chance of finding eggs inside Male Fire Dragon cave chests");
        MALE_CHEST_EGG_CHANCE = BUILDER.defineInRange("Male Fire Cave Chance", 0.4,0.0,1.0);
        BUILDER.pop();

        SPEC = BUILDER.build();
    }
    }


