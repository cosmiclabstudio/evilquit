package labs.cosmic.evilquit;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;

public class CommonClass {
    private static boolean shhh = false;
    public static void onClientTick(Minecraft minecraft) {
        if (InputConstants.isKeyDown(InputConstants.KEY_Q)) {
            if (!shhh) {
                // stop the spam
                shhh = true;
                Constants.LOG.info("It was a misinput! Calm down!");
            }
            minecraft.stop();
        }
    }
}
