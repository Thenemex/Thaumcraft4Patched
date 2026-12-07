package thaumcraft4patched.model.patch;

import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import thaumcraft4patched.config.Config;

public final class NodeTrackerHudPatch {

    private NodeTrackerHudPatch() {}

    public static ElementType getRenderEvent() {
        return Config.nodeTrackerMountedHudPatchEnabled
                ? ElementType.ALL : ElementType.EXPERIENCE;
    }
}
