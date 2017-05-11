package view.gamescreen.listeners;

import com.jfoenix.controls.JFXButton;

import javafx.event.Event;
import javafx.event.EventHandler;
import utils.enumerations.Status;
import view.ViewImpl;

/**
 * 
 * TODO.
 *
 */
public class GameStateButtonListener implements EventHandler<Event> {

    @Override
    public void handle(final Event evt) {
        if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.INITIALIZATION) || ViewImpl.getIstance().getController().getGameStatus().equals(Status.DEPLOYMENT)) {
            ViewImpl.getIstance().getController().checkDeployment(ViewImpl.getIstance().getDeployStateList());
            ViewImpl.getIstance().getDeployStateList().clear();
            if (ViewImpl.getIstance().isDeploymentFinished()) {
                ((JFXButton) evt.getSource()).setText("End Attack Phase");
            }
        } else if ((ViewImpl.getIstance().getController().getGameStatus().equals(Status.ATTACK))) {
            ViewImpl.getIstance().showTanksMovementDiag();
            ((JFXButton) evt.getSource()).setText("End Turn");
        } else if ((ViewImpl.getIstance().getController().getGameStatus().equals(Status.MOVEMENT))) {
            ViewImpl.getIstance().getController().endTurn();
            ((JFXButton) evt.getSource()).setText("End deploy Phase");
        }
    }

}
