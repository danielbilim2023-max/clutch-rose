package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.input.AbstractInput;

/**
 * Synthetic input used to trigger Minecraft buttons programmatically from the
 * desktop menu (1.21.11 routes button presses through {@code onPress(AbstractInput)}).
 */
@Environment(EnvType.CLIENT)
public final class MacInput {
    public static final AbstractInput ACTION = new AbstractInput() {
        @Override
        public int getKeycode() {
            return NOT_A_NUMBER;
        }

        @Override
        public int modifiers() {
            return 0;
        }
    };

    private MacInput() {
    }
}
