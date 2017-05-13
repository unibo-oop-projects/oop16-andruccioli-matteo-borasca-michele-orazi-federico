package view.gamescreen.listeners;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;
import model.player.PlayerInfo;
import model.state.StateInfo;
import utils.enumerations.Status;
import view.ViewImpl;
import view.gamescreen.FooterInfoBox;
import view.gamescreen.PlayerInfoSidebar;
import view.gamescreen.State;
import view.gamescreen.events.StateUpdatedEvent;

/**
 * 
 * Composite listener for a (view) State object; it's triggered every mouse click or whenever a {@link StateUpdatedEvent} is fired.
 *
 */
public class StateListener implements EventHandler<Event> {

    private final PlayerInfoSidebar sideBar;
    private final FooterInfoBox footer;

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
    private void handleMouseEvent(final MouseEvent evt) {
        this.sideBar.updateStateName(((State) evt.getSource()).getName());
        this.sideBar.updateOwnerName(((State) evt.getSource()).getOwner());
        this.sideBar.updateTanksNumber(((State) evt.getSource()).getTanks());

        if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.INITIALIZATION) || ViewImpl.getIstance().getController().getGameStatus().equals(Status.DEPLOYMENT)) {
            if (ViewImpl.getIstance().getTanksToDeploy() <= 0) {
                ViewImpl.getIstance().disableAllStates(true);
            } else {
                ViewImpl.getIstance().getDeployStateList().add(new Pair<StateInfo, Integer>(((State) evt.getSource()).getStateRef(), 1));
                ((State) evt.getSource()).updateBadge();
                ViewImpl.getIstance().setTanksToDeploy(ViewImpl.getIstance().getTanksToDeploy() - 1);
            }
        } else 
            if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.ATTACK)) {
                if (getActualPlayer().getStates().contains(((State) evt.getSource()).getStateRef())) {
                    this.footer.updateAtkStateName(((State) evt.getSource()).getName());
                    ViewImpl.getIstance().setAtkState(((State) evt.getSource()).getStateRef());
                } else {
                    this.footer.updateDefStateName(((State) evt.getSource()).getName());
                    ViewImpl.getIstance().setDefState(((State) evt.getSource()).getStateRef());
                }
            } else 
                if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.MOVEMENT)) {
                    if (getActualPlayer().getStates().contains(((State) evt.getSource()).getStateRef())) {
                        ViewImpl.getIstance().setAtkState(((State) evt.getSource()).getStateRef());
                    } else {
                        ViewImpl.getIstance().setDefState(((State) evt.getSource()).getStateRef());
                    }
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
        if (event instanceof MouseEvent && event.getEventType().equals(MouseEvent.MOUSE_CLICKED)) {
            handleMouseEvent((MouseEvent) event);
        }
        if (event instanceof StateUpdatedEvent) {
            handleActionEvent((StateUpdatedEvent) event);
        }
    }


    private PlayerInfo getActualPlayer() {
        return ViewImpl.getIstance().getPlayerList().getHead();
    }

}
