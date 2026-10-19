package dev.clutch.command.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.command.Command;
import dev.clutch.utils.ChatUtil;
import dev.clutch.utils.render.mesh.MeshDebugRenderer;

/**
 * Toggles {@link MeshDebugRenderer}, the live test draw for the ported SDF mesh
 * engine. Hidden utility command: {@code .meshdebug}.
 */
@Environment(EnvType.CLIENT)
public class MeshDebugCommand extends Command {
   public MeshDebugCommand() {
      super("meshdebug", ".meshdebug", "Toggle the ported SDF mesh debug sphere");
   }

   @Override
   public void execute(String[] args) {
      boolean on = MeshDebugRenderer.toggle();
      ChatUtil.addChatMessage("mesh debug " + (on ? "on" : "off"));
   }
}
