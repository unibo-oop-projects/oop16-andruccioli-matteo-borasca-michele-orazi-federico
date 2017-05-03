package view.gamescreen.listeners;

import java.util.Optional;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import model.player.PlayerInfo;
import view.ViewImpl;
import view.gamescreen.FooterInfoBox;
import view.gamescreen.PlayerInfoSidebar;
import view.gamescreen.State;
import view.gamescreen.events.StateUpdatedEvent;

/**
 * 
 * Lister of a state object.
 *
 */
public class StateListener implements EventHandler<Event> {

    private final PlayerInfoSidebar sideBar;
    private final FooterInfoBox footer;

    private Optional<State> selectedCountry = Optional.empty();

    /**
     * 
     * Class constructor.
     * 
     * @param sidebar
     *               Sidebar of the application.
     * 
     * @param footer
     *              Footer of the application. 
     * 
     */
    public StateListener(final PlayerInfoSidebar sidebar, final FooterInfoBox footer) {
        this.sideBar = sidebar;
        this.footer = footer;
    }

    /**
     * 
     * Action to be performed on a mouse click.
     * 
     * @param evt
     *              The mouse event (click).
     * 
     */
    public void handleActionEvent(final MouseEvent evt) {
        setSelectedCountry(((State) evt.getSource()));

        this.sideBar.updateStateName(((State) evt.getSource()).getName());
        this.sideBar.updateOwnerName(((State) evt.getSource()).getOwner());
        this.sideBar.updateTanksNumber(((State) evt.getSource()).getTanks());

        if (getActualPlayer().getStates().contains(((State) evt.getSource()).getStateRef())) {
            this.footer.updateAtkStateName(((State) evt.getSource()).getName());
        } else {
            this.footer.updateDefStateName(((State) evt.getSource()).getName());
        }
    }

    /**
     * 
     * Action to be performed when state list is updated.
     * 
     * @param evt
     *             The state updated event.
     * 
     */
    public void handleActionEvent(final StateUpdatedEvent evt) {
        ((State) evt.getSource()).updateTankIcon();
    }

    @Override
    public void handle(final Event event) {
        // TODO Auto-generated method stub
    }


    private PlayerInfo getActualPlayer() {
        return ViewImpl.getIstance().getPlayerList().get(0);
    }

    private void resetStyle(final State country) {
        country.setId(null);
    }

    private void setSelectedCountry(final State country) {
        this.selectedCountry.ifPresent(o -> resetStyle(o));

        country.setId("selected");
        this.selectedCountry = Optional.of(country);
    }

}
