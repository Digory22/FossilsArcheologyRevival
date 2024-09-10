package fossilsarcheology.client.event;

import dev.architectury.event.CompoundEventResult;
import dev.architectury.event.events.client.ClientGuiEvent;
import net.minecraft.client.gui.screens.Screen;

public class FossilMainMenuEvent {
    public FossilMainMenuEvent() {
        ClientGuiEvent.SET_SCREEN.register(this::onGuiOpened);
    }

    public CompoundEventResult<Screen> onGuiOpened(Screen screen) {
        /*if (Revival.CONFIG_OPTIONS.customMainMenu && screen instanceof TitleScreen && !(screen instanceof FAMainMenuGUI)) {
            return CompoundEventResult.interruptFalse(new FAMainMenuGUI());
        }*/

        return CompoundEventResult.pass();
    }
}