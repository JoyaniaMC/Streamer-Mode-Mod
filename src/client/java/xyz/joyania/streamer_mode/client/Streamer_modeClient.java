package xyz.joyania.streamer_mode.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ParticleStatus;
import org.w3c.dom.Text;
import xyz.joyania.streamer_mode.Streamer_mode;

import java.nio.file.Path;
import java.util.Properties;

public class Streamer_modeClient implements ClientModInitializer {

    KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Streamer_mode.id("streamer_mode")
    );

    KeyMapping toggleStreamerMode = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.streamer_mode.toggle_mode",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_Z,
                this.CATEGORY
    ));

     KeyMapping saveStreamerSettings = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.streamer_mode.save_config",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_R,
                    this.CATEGORY
            ));
    public class settings {
        public static int rd = Minecraft.getInstance().options.renderDistance().get();
        public static CloudStatus cloud = Minecraft.getInstance().options.getCloudStatus();
        public static ParticleStatus particles = Minecraft.getInstance().options.particles().get();
        public static int maxfram = Minecraft.getInstance().options.framerateLimit().get();
        public static int minimap = Minecraft.getInstance().options.mipmapLevels().get();
        public static boolean leaves = Minecraft.getInstance().options.cutoutLeaves().get();
    }
    public class streamer_settings {
        public static int rd = Minecraft.getInstance().options.renderDistance().get();
        public static CloudStatus cloud = Minecraft.getInstance().options.getCloudStatus();
        public static ParticleStatus particles = Minecraft.getInstance().options.particles().get();
        public static int maxfram = Minecraft.getInstance().options.framerateLimit().get();
        public static int minimap = Minecraft.getInstance().options.mipmapLevels().get();
        public static boolean leaves = Minecraft.getInstance().options.cutoutLeaves().get();
    }
    private static boolean seentoast = false;
    public static boolean toggled = false;
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHight) -> {
            if (screen instanceof TitleScreen && !seentoast) {
                seentoast = true;
                SystemToast.add(
                        client.gui.toastManager(),
                        SystemToast.SystemToastId.NARRATOR_TOGGLE,
                        Component.literal("Streamer Mode Settings Reset"),
                        Component.literal("Please save your streamer settings again to use custom settings!"));

            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while(this.saveStreamerSettings.consumeClick()) {
                if (client.player == null) return;
                streamer_settings.rd = Minecraft.getInstance().options.renderDistance().get();
                streamer_settings.cloud = Minecraft.getInstance().options.getCloudStatus();
                streamer_settings.particles = Minecraft.getInstance().options.particles().get();
                streamer_settings.maxfram = Minecraft.getInstance().options.framerateLimit().get();
                streamer_settings.minimap = Minecraft.getInstance().options.mipmapLevels().get();
                streamer_settings.leaves = Minecraft.getInstance().options.cutoutLeaves().get();

                MutableComponent saved = Component.literal("You have ѕᴀᴠᴇᴅ your streamer mode settings!\nSettings Saves: Render Distance, Clouds, Particles, Max Framerate, MipMap, Leaves")
                        .withStyle(ChatFormatting.GRAY);
                client.player.sendSystemMessage(saved);
            }

        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while(this.toggleStreamerMode.consumeClick()) {
                if (client.player == null) return;
                if (!this.toggled) { // It is enabled
                    toggled = true;
                    MutableComponent toggledON = Component.literal("You have ᴇɴᴀʙʟᴇᴅ streamer mode")
                            .withStyle(ChatFormatting.GRAY);
                    client.player.sendSystemMessage(toggledON);

                    settings.rd = Minecraft.getInstance().options.renderDistance().get();
                    settings.cloud = Minecraft.getInstance().options.getCloudStatus();
                    settings.particles = Minecraft.getInstance().options.particles().get();
                    settings.maxfram = Minecraft.getInstance().options.framerateLimit().get();
                    settings.minimap = Minecraft.getInstance().options.mipmapLevels().get();
                    settings.leaves = Minecraft.getInstance().options.cutoutLeaves().get();

                    Minecraft.getInstance().options.renderDistance().set(streamer_settings.rd);
                    Minecraft.getInstance().options.cloudStatus().set(streamer_settings.cloud);
                    Minecraft.getInstance().options.particles().set(streamer_settings.particles);
                    Minecraft.getInstance().options.framerateLimit().set(streamer_settings.maxfram);
                    Minecraft.getInstance().options.mipmapLevels().set(streamer_settings.minimap);
                    Minecraft.getInstance().options.cutoutLeaves().set(streamer_settings.leaves);
                    client.options.save();



                } else {
                    toggled = false;
                    MutableComponent toggledOFF = Component.literal("You have ᴅɪѕᴀʙʟᴇᴅ streamer mode")
                            .withStyle(ChatFormatting.GRAY);
                    client.player.sendSystemMessage(toggledOFF);
                    Minecraft.getInstance().options.renderDistance().set(settings.rd);
                    Minecraft.getInstance().options.cloudStatus().set(settings.cloud);
                    Minecraft.getInstance().options.particles().set(settings.particles);
                    Minecraft.getInstance().options.framerateLimit().set(settings.maxfram);
                    Minecraft.getInstance().options.mipmapLevels().set(settings.minimap);
                    Minecraft.getInstance().options.cutoutLeaves().set(settings.leaves);
                    client.options.save();
                }
            }

        });
    }
}
