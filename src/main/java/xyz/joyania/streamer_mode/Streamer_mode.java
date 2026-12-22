package xyz.joyania.streamer_mode;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class Streamer_mode implements ModInitializer {


    public static Identifier id(String streamerMode) {
        return Identifier.fromNamespaceAndPath("streamer_mode", streamerMode);
    }

    @Override
    public void onInitialize() {
    }
}
