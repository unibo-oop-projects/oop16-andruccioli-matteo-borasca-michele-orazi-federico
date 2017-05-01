package view;

import java.util.List;
import java.util.Set;

import controller.SurrogateController;
import javafx.application.Application;
import javafx.util.Pair;
import model.player.PlayerInfo;
import model.state.StateInfo;
import view.mainmenu.MainMenu;

/**
 * 
 * 
 * Main class of program's view. It implements methods written into View interface.
 *
 */
public class ViewImpl implements View {

    private static SurrogateController controller;
    private List<PlayerInfo> playerList;
    private Set<StateInfo> stateList;

    /**
     * 
     * Class constructor.
     * 
     * @param c
     *          Reference to Controller interface.
     * 
     */
    public ViewImpl(final SurrogateController c) {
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
        // TODO Auto-generated method stub

    }

    @Override
    public void updateInfoPlayer() {
        // TODO Auto-generated method stub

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
        // TODO Auto-generated method stub

    }

    @Override
    public void printError(String error) {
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
    protected List<PlayerInfo> getPlayerList() {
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
    protected Set<StateInfo> getStateList() {
        return this.stateList;
    }

    @Override
    public void updateLog(String msg) {
        // TODO Auto-generated method stub
        
    }

}
