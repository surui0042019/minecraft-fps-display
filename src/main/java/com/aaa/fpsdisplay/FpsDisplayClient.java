package com.aaa.fpsdisplay;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.extensions.IKeyMappingExtension;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.settings.KeyModifier;
import net.neoforged.neoforge.common.NeoForge;
import org.lwjgl.glfw.GLFW;

@Mod(value = FpsDisplay.MOD_ID, dist = Dist.CLIENT)
public final class FpsDisplayClient {
    private static final String KEY_CATEGORY = "key.categories.fpsdisplay";
    private static final ResourceLocation FPS_LAYER_ID =
            ResourceLocation.fromNamespaceAndPath(FpsDisplay.MOD_ID, "fps_text");

    private static final KeyMapping DECREASE_SIZE = new KeyMapping(
            "key.fpsdisplay.decrease_size",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_DOWN,
            KEY_CATEGORY
    );

    private static final KeyMapping INCREASE_SIZE = new KeyMapping(
            "key.fpsdisplay.increase_size",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UP,
            KEY_CATEGORY
    );

    private static final KeyMapping TOGGLE_VISIBILITY = createAltMapping(
            "key.fpsdisplay.toggle_visibility", GLFW.GLFW_KEY_H
    );

    public FpsDisplayClient(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::registerKeyMappings);
        modEventBus.addListener(this::registerGuiLayers);
        NeoForge.EVENT_BUS.addListener(this::onClientTick);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    private void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(DECREASE_SIZE);
        event.register(INCREASE_SIZE);
        event.register(TOGGLE_VISIBILITY);
    }

    private void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(FPS_LAYER_ID, this::renderFps);
    }

    private void onClientTick(ClientTickEvent.Post event) {
        while (TOGGLE_VISIBILITY.consumeClick()) {
            boolean visible = !Config.isFpsShown();
            Config.setFpsShown(visible);

            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player != null) {
                minecraft.player.displayClientMessage(
                        Component.literal("FPS\u663e\u793a:" + (visible ? "\u5f00" : "\u5173")),
                        true
                );
            }
        }

        boolean changed = false;
        int newSize = Config.getFontSizePercent();

        while (DECREASE_SIZE.consumeClick()) {
            newSize -= Config.FONT_SIZE_STEP;
            changed = true;
        }
        while (INCREASE_SIZE.consumeClick()) {
            newSize += Config.FONT_SIZE_STEP;
            changed = true;
        }

        if (changed) {
            newSize = Math.max(Config.MIN_FONT_SIZE_PERCENT, Math.min(Config.MAX_FONT_SIZE_PERCENT, newSize));
            Config.setFontSizePercent(newSize);

            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player != null) {
                minecraft.player.displayClientMessage(
                        Component.literal("FPS\u5b57\u53f7:" + newSize + "%"),
                        true
                );
            }
        }
    }

    private void renderFps(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!Config.isFpsShown() || minecraft.level == null || minecraft.player == null || minecraft.options.hideGui) {
            return;
        }

        float scale = Config.getFontSizePercent() / 100.0F;
        int padding = 8;
        String label = "FPS:";
        String fps = Integer.toString(minecraft.getFps());
        int x = Math.round(padding / scale);
        int y = Math.round(padding / scale);

        graphics.pose().pushPose();
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.drawString(minecraft.font, label, x, y, 0xFFFFFFFF, true);
        graphics.drawString(
                minecraft.font,
                fps,
                x + minecraft.font.width(label),
                y,
                getFpsColor(minecraft.getFps()),
                true
        );
        graphics.pose().popPose();
    }

    private static int getFpsColor(int fps) {
        if (fps >= 120) {
            return 0xFF55FF55;
        }
        if (fps >= 90) {
            return 0xFFAAFF55;
        }
        if (fps >= 60) {
            return 0xFFFFFF55;
        }
        if (fps >= 40) {
            return 0xFFFFAA00;
        }
        return 0xFFFF5555;
    }

    private static KeyMapping createAltMapping(String translationKey, int keyCode) {
        KeyMapping mapping = new KeyMapping(translationKey, InputConstants.Type.KEYSYM, keyCode, KEY_CATEGORY);
        ((IKeyMappingExtension) mapping).setKeyModifierAndCode(
                KeyModifier.ALT,
                InputConstants.Type.KEYSYM.getOrCreate(keyCode)
        );
        return mapping;
    }
}
