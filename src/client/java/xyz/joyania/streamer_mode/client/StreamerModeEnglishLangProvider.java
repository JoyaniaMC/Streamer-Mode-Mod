package xyz.joyania.streamer_mode.client;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class StreamerModeEnglishLangProvider extends FabricLanguageProvider {

    public StreamerModeEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("key.category.streamer_mode.streamer_mode", "Streamer Mode");
        translationBuilder.add("key.streamer_mode.toggle_mode", "Toggle Streamer Mode");
        translationBuilder.add("key.streamer_mode.save_config", "Save your streamer mode settings");

    }

}
