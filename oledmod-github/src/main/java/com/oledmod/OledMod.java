package com.oledmod;

import com.oledmod.mixin.GameRendererInvoker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class OledMod implements ClientModInitializer {
    public static final Identifier SHADER = Identifier.of("oledmod", "oled");

    private static KeyBinding openKey;
    private static boolean shaderApplied = false;

    @Override
    public void onInitializeClient() {
        OledConfig.load();

        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.oledmod.open", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, "category.oledmod"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.wasPressed()) {
                client.setScreen(new OledScreen());
            }
            if (client.world == null) {
                shaderApplied = false;
                return;
            }
            applyShader(client);
        });
    }

    private static void applyShader(MinecraftClient client) {
        GameRendererInvoker gr = (GameRendererInvoker) client.gameRenderer;
        if (OledConfig.oled && !shaderApplied) {
            gr.oledmod$setPostProcessor(SHADER);
            shaderApplied = true;
        } else if (!OledConfig.oled && shaderApplied) {
            client.gameRenderer.clearPostProcessor();
            shaderApplied = false;
        }
    }

    public static void applyRefresh() {
        MinecraftClient mc = MinecraftClient.getInstance();
        mc.options.getEnableVsync().setValue(false);
        OledConfig.save();
    }
}
