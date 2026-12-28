package com.edgerunners.sandevistan.client;

import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class KeyBinds {

    private KeyBinds() {
    }

    public static final String CATEGORY = "key.categories.sandevistan";

    public static final KeyMapping ACTIVATE =
            new KeyMapping("key.sandevistan.activate", GLFW.GLFW_KEY_R, CATEGORY);
}
