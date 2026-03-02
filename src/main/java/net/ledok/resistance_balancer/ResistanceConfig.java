package net.ledok.resistance_balancer;

import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ResistanceConfig {

    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "resistance_balancer.properties");
    private static final Properties PROPERTIES = new Properties();

    // Default value: 5% reduction per level
    public static int reductionPercentage = 5;

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileInputStream in = new FileInputStream(CONFIG_FILE)) {
                PROPERTIES.load(in);
                String value = PROPERTIES.getProperty("reductionPercentage");
                if (value != null) {
                    try {
                        reductionPercentage = Math.max(1, Math.min(100, Integer.parseInt(value)));
                        save();
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid number format in config, using default: " + reductionPercentage);
                    }
                }
            } catch (IOException e) {
                System.err.println("Failed to load resistance_balancer config: " + e.getMessage());
            }
        } else {
            // If config doesn't exist, save the default values
            save();
        }
    }

    public static void save() {
        PROPERTIES.setProperty("reductionPercentage", String.valueOf(reductionPercentage));
        try (FileOutputStream out = new FileOutputStream(CONFIG_FILE)) {
            PROPERTIES.store(out, "Resistance Balancer Configuration - reductionPercentage: % reduction per level (1-100)");
        } catch (IOException e) {
            System.err.println("Failed to save resistance_balancer config: " + e.getMessage());
        }
    }
}
