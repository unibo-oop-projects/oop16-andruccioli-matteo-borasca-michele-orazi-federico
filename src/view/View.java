package view;

import java.util.List;
import java.util.Optional;

import javafx.util.Pair;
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
     */
    void setGameList();

    /**
     * 
     * Checks for changes in states and update the current view.
     * 
     */
    void updateStaes();

    /**
     * 
     * Show the info of current player.
     * 
     */
    void updateInfoPlayer();

    /**
     * 
     * Return the State(s) linked to the number of tanks to be added in it(s).
     * 
     * @return an Optional of a list containing pair with the State selected and the number of tanks to add in it.
     * 
     */
    Optional<List<Pair<State, Integer>>> deployTanks();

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