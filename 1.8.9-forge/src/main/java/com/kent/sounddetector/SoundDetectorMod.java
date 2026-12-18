package com.kent.sounddetector;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.lwjgl.input.Keyboard;

import java.io.File;

@Mod(modid = SoundDetectorMod.MODID, name = SoundDetectorMod.NAME, version = SoundDetectorMod.VERSION, clientSideOnly = true)
public class SoundDetectorMod {
    public static final String MODID = "sounddetector";
    public static final String NAME = "Sound Detector";
    public static final String VERSION = "1.2";

    public static KeyBinding toggleKey;
    public static Configuration config;
    public static boolean enabled = true;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        config = new Configuration(new File(event.getModConfigurationDirectory(), "SoundDetector.cfg"));
        config.load();
        enabled = config.getBoolean("enabled", Configuration.CATEGORY_GENERAL, true,
                "Sound Detector enabled on startup");
        if (config.hasChanged()) config.save();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        toggleKey = new KeyBinding("key.sounddetector.toggle", Keyboard.KEY_NONE, "key.categories.sounddetector");
        ClientRegistry.registerKeyBinding(toggleKey);
        MinecraftForge.EVENT_BUS.register(new SoundEventHandler());
    }
}