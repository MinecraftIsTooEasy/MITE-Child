package net.wensc.mitemod.child.client.input;

import moddedmite.rustedironcore.api.event.events.KeybindingRegisterEvent;
import moddedmite.rustedironcore.api.keybinding.KeybindingV1;
import net.minecraft.ResourceLocation;
import org.lwjgl.input.Keyboard;

public final class ChildKeyBindings {

    public static KeybindingV1 TOGGLE_CHILD;

    private ChildKeyBindings() {}

    public static void register(KeybindingRegisterEvent event) {
        KeybindingV1.Category category = event.registerCategory(new ResourceLocation("child", "general"));
        TOGGLE_CHILD = new KeybindingV1("key.child", Keyboard.KEY_C, category);
        event.register(TOGGLE_CHILD);
    }
}
