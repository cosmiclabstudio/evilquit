package labs.cosmic.evilquit;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class EvilQuit {

    public EvilQuit() {
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> CommonClass.onClientTick(Minecraft.getInstance()));
    }
}
