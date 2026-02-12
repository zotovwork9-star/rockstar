package moscow.rockstar;

import moscow.rockstar.framework.shader.GlProgram;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;

public class RockstarResourceListener implements SimpleSynchronousResourceReloadListener {
    @Override
    public Identifier getFabricId() {
        return Rockstar.id("after_shader_load");
    }

    @Override
    public void reload(ResourceManager manager) {
        GlProgram.loadAndSetupPrograms();
    }
}