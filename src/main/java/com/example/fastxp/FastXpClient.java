package com.example.fastxp;

import com.example.fastxp.mixin.MinecraftClientAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

public class FastXpClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.currentScreen != null) return;
            boolean holdingXp = client.player.getMainHandStack().isOf(Items.EXPERIENCE_BOTTLE)
                    || client.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE);
            if (holdingXp && client.options.useKey.isPressed()) {
                ((MinecraftClientAccessor) MinecraftClient.getInstance()).fastxp$setItemUseCooldown(0);
            }
        });
    }
}
