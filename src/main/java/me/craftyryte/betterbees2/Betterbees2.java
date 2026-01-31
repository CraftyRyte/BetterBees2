package me.craftyryte.betterbees2;

import net.fabricmc.api.ModInitializer;

public class Betterbees2 implements ModInitializer {
    public static String MOD_ID = "betterbees2";
    @Override
    public void onInitialize() {
        ModItems.initialize();
    }
}
