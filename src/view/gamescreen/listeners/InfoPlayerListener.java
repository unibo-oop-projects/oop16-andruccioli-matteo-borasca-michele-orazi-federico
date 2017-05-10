package view.gamescreen.listeners;

import javafx.event.EventHandler;
import view.gamescreen.events.InfoPlayerEvent;
import view.ViewImpl;
import view.gamescreen.PlayerInfoSidebar;

/**
 * 
 * Listener that activates when player list is updated (e.g.: every turn start).
 *
 */
public class InfoPlayerListener implements EventHandler<InfoPlayerEvent> {

    @Override
    public void handle(final InfoPlayerEvent e) {
        ((PlayerInfoSidebar) e.getSource()).updatePlayerName(ViewImpl.getIstance().getPlayerList().getHead().getName());
        ((PlayerInfoSidebar) e.getSource()).updatePlayerTarget(ViewImpl.getIstance().getPlayerList().getHead().getAim().toString());
    }
}