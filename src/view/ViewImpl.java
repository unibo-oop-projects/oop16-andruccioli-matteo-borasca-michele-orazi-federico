package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import controller.SurrogateController;
import javafx.application.Application;
import javafx.event.Event;
import javafx.util.Pair;
import model.player.PlayerInfo;
import model.state.StateInfo;
import view.gamescreen.FooterInfoBox;
import view.gamescreen.events.InfoPlayerEvent;
import view.gamescreen.events.StateUpdatedEvent;
import view.mainmenu.MainMenu;

/**
 * 
 * 
 * Main class of program's view. It implements methods written into View interface.
 *
 */
public final class ViewImpl implements View {

    private static SurrogateController controller;
    private List<PlayerInfo> playerList;
    private Set<StateInfo> stateList;

    private static ViewImpl istance;

    /**
     * Singleton creator.
     * 
     * @param c
     *          Controller to be set.
     * 
     * @return
     *          Actual ViewImpl object.
     */
    public static ViewImpl create(final SurrogateController c) {
        synchronized (ViewImpl.class) {
            if (istance == null) {
                istance = new ViewImpl(c);
            }
        }
        return istance;
    }

    /**
     * 
     * Singleton getter.
     * 
     * @return
     *          Actual ViewImpl object.
     */
    public static ViewImpl getIstance() {
        return istance;
    }

    /**
     * 
     * Class constructor.
     * 
     * @param c
     *          Reference to Controller interface.
     * 
     */
    private ViewImpl(final SurrogateController c) {
        setController(c);
    }

    @Override
    public void startView() {
        Application.launch(MainMenu.class);
    }

    @Override
    public void setGameList(final List<PlayerInfo> playerList, final Set<StateInfo> stateList) {
        this.playerList = playerList;
        this.stateList = stateList;
    }

    @Override
    public void updateStates() {
        final Event updateStateEvt = new StateUpdatedEvent();
        Event.fireEvent(Event.NULL_SOURCE_TARGET, updateStateEvt);
    }

    @Override
    public void updateInfoPlayer() {
        final Event updatePlayerInfoEvt = new InfoPlayerEvent();
        Event.fireEvent(Event.NULL_SOURCE_TARGET, updatePlayerInfoEvt);

    }

    @Override
    public void deployTanks() {
        // TODO Auto-generated method stub

    }

    @Override
    public void revertAction() {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateStates(final List<Pair<StateInfo, Integer>> assignment) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateDice(final List<Pair<Integer, Integer>> diceValue) {
        final List<Integer> atkDice = new ArrayList<>();
        final List<Integer> defDice = new ArrayList<>();

        diceValue.iterator().forEachRemaining(d -> {
            atkDice.add(d.getKey());
            defDice.add(d.getValue());
        });

        FooterInfoBox.updateAtkDice(atkDice);
        FooterInfoBox.updateDefDice(defDice);
    }

    @Override
    public void printError(final String error) {
        // TODO Auto-generated method stub

    }

    @Override
    public void showVictory() {
        // TODO Auto-generated method stub

    }

    @Override
    public void deployPhaseFinished() {
        // TODO Auto-generated method stub

    }

    @Override
    public void aIAttackPhaseFinished() {
        // TODO Auto-generated method stub
    }

    /**
     * 
     * Setter for the controller.
     * 
     * @param c
     *          Controller of the game.
     * 
     */
    private void setController(final SurrogateController c) {
        ViewImpl.controller = c;
    }

    /**
     * 
     * Getter for the controller.
     * 
     * @return
     *          Return the controller of the game.
     */
    public static SurrogateController getController() {
        return ViewImpl.controller;
    }

    /**
     * 
     * Getter for playerList.
     * 
     * @return
     *          Return the player list of the game.
     * 
     */
    public List<PlayerInfo> getPlayerList() {
        return this.playerList;
    }

    /**
     * 
     * Getter for stateList.
     * 
     * @return
     *          Return the state list of the game.
     * 
     */
    public Set<StateInfo> getStateList() {
        return this.stateList;
    }

    @Override
    public void updateLog(final String msg) {
        // TODO Auto-generated method stub
    }

}
