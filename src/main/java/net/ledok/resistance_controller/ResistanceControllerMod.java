package net.ledok.resistance_controller;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

public class ResistanceControllerMod implements ModInitializer {

    @Override
    public void onInitialize() {
        // Load the configuration file on startup
        ResistanceControllerConfig.load();

        // Register a listener to reload the config when the server reloads (e.g., /reload command)
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
            if (success) {
                ResistanceControllerConfig.load();
                System.out.println("Resistance Controller config reloaded!");
            }
        });
    }
}
