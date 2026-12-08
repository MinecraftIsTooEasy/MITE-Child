package net.wensc.mitemod.child;

import moddedmite.rustedironcore.api.event.Handlers;
import net.fabricmc.api.ModInitializer;
import net.xiaoyu233.fml.FishModLoader;
import net.xiaoyu233.fml.ModResourceManager;
import net.xiaoyu233.fml.reload.event.MITEEvents;
import net.wensc.mitemod.child.client.input.ChildKeyBindings;

@SuppressWarnings("UnstableApiUsage")
public class MITEChildMod implements ModInitializer {

    public void onInitialize() {
        ModResourceManager.addResourcePackDomain("child");
        MITEEvents.MITE_EVENT_BUS.register(new ChildEvents());
        if (!FishModLoader.isServer()) {
            Handlers.Keybinding.register(ChildKeyBindings::register);
        }
    }
}
