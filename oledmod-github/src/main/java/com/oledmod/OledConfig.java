package com.oledmod;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class OledConfig {
    public static final int[] RATES = {60, 144, 240, 360, 540};

    public static int hz = 144;
    public static boolean oled = true;

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("oledmod.properties");
    }

    public static void load() {
        try {
            if (!Files.exists(file())) return;
            Properties p = new Properties();
            p.load(Files.newInputStream(file()));
            hz = Integer.parseInt(p.getProperty("hz", "144"));
            oled = Boolean.parseBoolean(p.getProperty("oled", "true"));
        } catch (Exception ignored) {}
    }

    public static void save() {
        try {
            Properties p = new Properties();
            p.setProperty("hz", String.valueOf(hz));
            p.setProperty("oled", String.valueOf(oled));
            p.store(Files.newOutputStream(file()), "OLED Mod");
        } catch (Exception ignored) {}
    }
}
