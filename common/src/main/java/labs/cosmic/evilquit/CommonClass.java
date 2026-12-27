package labs.cosmic.evilquit;

import labs.cosmic.evilquit.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;

public class CommonClass {
    public static void init() {
        if (Services.PLATFORM.isModLoaded("evilquit")) {
            Constants.LOG.info("It was a misinput! Calm down!");
        }
    }
}
