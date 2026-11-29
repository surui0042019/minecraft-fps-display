package com.aaa.fpsdisplay;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    public static final int MIN_FONT_SIZE_PERCENT = 50;
    public static final int MAX_FONT_SIZE_PERCENT = 400;
    public static final int FONT_SIZE_STEP = 10;

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue FONT_SIZE_PERCENT = BUILDER
            .comment("FPS text size percentage. 100 means the normal Minecraft font size.")
            .translation("fpsdisplay.configuration.fontSizePercent")
            .defineInRange("fontSizePercent", 50, MIN_FONT_SIZE_PERCENT, MAX_FONT_SIZE_PERCENT);

    public static final ModConfigSpec.BooleanValue SHOW_FPS = BUILDER
            .comment("Whether the FPS overlay is visible.")
            .translation("fpsdisplay.configuration.showFps")
            .define("showFps", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {
    }

    public static int getFontSizePercent() {
        return FONT_SIZE_PERCENT.getAsInt();
    }

    public static void setFontSizePercent(int value) {
        FONT_SIZE_PERCENT.set(Math.max(MIN_FONT_SIZE_PERCENT, Math.min(MAX_FONT_SIZE_PERCENT, value)));
        FONT_SIZE_PERCENT.save();
    }

    public static boolean isFpsShown() {
        return SHOW_FPS.getAsBoolean();
    }

    public static void setFpsShown(boolean shown) {
        SHOW_FPS.set(shown);
        SHOW_FPS.save();
    }
}
