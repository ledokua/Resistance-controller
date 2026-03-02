package net.ledok.resistance_balancer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

public class ResistanceBalancerMod implements ModInitializer {

    @Override
    public void onInitialize() {
        // Load the configuration file on startup
        ResistanceConfig.load();

        // Register a listener to reload the config when the server reloads (e.g., /reload command)
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
            if (success) {
                ResistanceConfig.load();
                System.out.println("Resistance Controller config reloaded!");
            }
        });
    }
}
