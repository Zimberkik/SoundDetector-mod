package com.kent.sounddetector;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SoundEventHandler {
    private static final String FILE_NAME = "sounds_log.txt";
    private static final int FLUSH_INTERVAL_TICKS = 20; // 1 секунда

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
    private final StringBuilder buffer = new StringBuilder();
    private int tickCounter = 0;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        // переключение
        if (SoundDetectorMod.toggleKey != null && SoundDetectorMod.toggleKey.isPressed()) {
            // сбрасываем накопленное ПЕРЕД выключением, чтобы не потерять
            flushBuffer();
            SoundDetectorMod.enabled = !SoundDetectorMod.enabled;

            SoundDetectorMod.config.get(Configuration.CATEGORY_GENERAL, "enabled", true)
                    .set(SoundDetectorMod.enabled);
            if (SoundDetectorMod.config.hasChanged()) SoundDetectorMod.config.save();

            Minecraft mc = Minecraft.getMinecraft();
            if (mc.thePlayer != null) {
                String state = SoundDetectorMod.enabled
                        ? EnumChatFormatting.GREEN + "ON"
                        : EnumChatFormatting.RED + "OFF";
                mc.thePlayer.addChatMessage(new ChatComponentText(
                        EnumChatFormatting.GOLD + "[SoundDetector] " + state));
            }
        }

        // периодический сброс буфера на диск
        if (++tickCounter >= FLUSH_INTERVAL_TICKS) {
            tickCounter = 0;
            flushBuffer();
        }
    }

    @SubscribeEvent
    public void onPlaySound(PlaySoundEvent event) {
        if (!SoundDetectorMod.enabled) return;
        if (event.name == null || event.name.isEmpty()) return;

        String timestamp = dateFormat.format(new Date());
        buffer.append(timestamp).append(" - ").append(event.name).append('\n');
    }

    private void flushBuffer() {
        if (buffer.length() == 0) return;
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            out.print(buffer);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            buffer.setLength(0);
        }
    }
}