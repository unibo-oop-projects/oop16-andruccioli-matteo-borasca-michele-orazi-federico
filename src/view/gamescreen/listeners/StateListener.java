package view.gamescreen.listeners;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.util.Pair;
import model.player.PlayerInfo;
import model.state.StateInfo;
import utils.enumerations.Status;
import view.ViewImpl;
import view.gamescreen.FooterBattleInfo;
import view.gamescreen.FooterPlayerInfo;
import view.gamescreen.State;
import view.gamescreen.events.StateUpdatedEvent;

/**
 * 
 * Composite listener for a (view) State object; it's triggered every mouse click or whenever a {@link StateUpdatedEvent} is fired.
 *
 */
public class StateListener implements EventHandler<Event> {

    private final FooterPlayerInfo fpi;
    private final FooterBattleInfo fbi;

    /**
     * 
     * Class constructor.
     * 
     * @param fpi
     *              Footer of the application.
     * 
     * @param fbi
     *              Footer of the application. 
     * 
     */
    public StateListener(final FooterPlayerInfo fpi, final FooterBattleInfo fbi) {
        this.fpi = fpi;
        this.fbi = fbi;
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
        this.fpi.updateStateName(((State) evt.getSource()).getName());
        this.fpi.updateOwnerName(((State) evt.getSource()).getOwner());
        this.fpi.updateTanksNumber(((State) evt.getSource()).getTanks());

        if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.INITIALIZATION) || ViewImpl.getIstance().getController().getGameStatus().equals(Status.DEPLOYMENT)) {
            ViewImpl.getIstance().getDeployStateList().add(new Pair<StateInfo, Integer>(((State) evt.getSource()).getStateRef(), 1));
            ((State) evt.getSource()).updateBadge();
            ViewImpl.getIstance().setTanksToDeploy(ViewImpl.getIstance().getTanksToDeploy() - 1);
            if (ViewImpl.getIstance().getTanksToDeploy() < 1) {
                ViewImpl.getIstance().disableAllStates(true);
            }
        } else 
            if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.ATTACK)) {
                if (getActualPlayer().getStates().contains(((State) evt.getSource()).getStateRef())) {
                    this.fbi.updateAtkStateName(((State) evt.getSource()).getName());
                    ViewImpl.getIstance().setAtkState(((State) evt.getSource()).getStateRef());
                } else {
                    this.fbi.updateDefStateName(((State) evt.getSource()).getName());
                    ViewImpl.getIstance().setDefState(((State) evt.getSource()).getStateRef());
                }
            } else 
                if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.ATTACK)) {
                    if (getActualPlayer().getStates().contains(((State) evt.getSource()).getStateRef()) && !ViewImpl.getIstance().getFromState().isPresent()) {
                        ViewImpl.getIstance().setFromState((((State) evt.getSource()).getStateRef()));
                    } else {
                           if (ViewImpl.getIstance().getFromState().get().getNeighbouringStates().contains(((State) evt.getSource()).getStateRef())) {
                               ViewImpl.getIstance().setToState(((State) evt.getSource()).getStateRef());
                           } else {
                               ViewImpl.getIstance().setFromState(((State) evt.getSource()).getStateRef());
                           }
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
