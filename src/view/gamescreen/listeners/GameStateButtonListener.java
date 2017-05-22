package view.gamescreen.listeners;

import java.util.ArrayList;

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
        if ((ViewImpl.getIstance().getController().getGameStatus().equals(Status.INITIALIZATION) || ViewImpl.getIstance().getController().getGameStatus().equals(Status.DEPLOYMENT)) && ViewImpl.getIstance().getTanksToDeploy() == 0) {
            ViewImpl.getIstance().getController().checkDeployment(new ArrayList<>(ViewImpl.getIstance().getDeployStateList()));
            ViewImpl.getIstance().getDeployStateList().clear();
            if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.DEPLOYMENT)) {
                ((JFXButton) evt.getSource()).setText("End Attack Phase");
                ViewImpl.getIstance().disableAllStates(false);
            }
            ViewImpl.getIstance().resetView();
        } else if ((ViewImpl.getIstance().getController().getGameStatus().equals(Status.ATTACK))) {
            ViewImpl.getIstance().showTanksMovementDiag();
            ((JFXButton) evt.getSource()).setText("End Turn");
            ViewImpl.getIstance().resetView();
        } else if ((ViewImpl.getIstance().getController().getGameStatus().equals(Status.MOVEMENT))) {
            ViewImpl.getIstance().getController().endTurn();
            ((JFXButton) evt.getSource()).setText("End Deploy Phase");
            ViewImpl.getIstance().resetView();
        }
        //ViewImpl.getIstance().showVictory();
    }

}
