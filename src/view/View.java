package view;

import java.util.List;
import java.util.Set;

import javafx.util.Pair;
import model.AttackManager;
import model.Player;
import model.State;

/**
 * 
 * Interface for a generic View.
 *
 */
public interface View {

    /**
     * 
     * Start the GUI and show mainmenu.
     * 
     */
    void startView();

    /**
     * 
     * Set the reference to playerList and stateList.
     * 
     * @param playerList
     *                      List of players of the current game.
     *
     *@param stateList
     *                      List of all states.
     * 
     *@param attackManager
     *                      Reference to model's AttackManger.
     * 
     */
    void setGameList(final List<Player> playerList, final Set<State> stateList, final AttackManager attackManager);

    /**
     * 
     * Checks for changes in states and update the current view.
     * 
     */
    void updateStates();

    /**
     * 
     * Show the info of current player.
     * 
     */
    void updateInfoPlayer();

    /**
     * 
     * Predispose GUI to tank's "manual insertion" by user interaction.
     * 
     */
    void deployTanks();

    /**
     * 
     * Show an error message.
     * Due to an error in the selection of the states it make repeat the selection phase.
     * 
     */
    void revertAction();

    /**
     * 
     * Update the view. Show the action made by AI.
     * 
     * @param assignment
     *                   List of pair with State selected by AI linked with the number of tanks to add in it.
     * 
     */
    void updateState(List<Pair<State, Integer>> assignment);

    /**
     * 
     * Update the view after a battle.
     * 
     */
    void updateView();

    /**
     * 
     * Print an error message on screen.
     * 
     * @param error
     *               An error message to be displayed.
     * 
     */
    void printError(final String error);

    /**
     * 
     * If a player completed his objective close the Gameplay View and show another to celebrate the winner.
     * 
     */
    void showVictory();
}