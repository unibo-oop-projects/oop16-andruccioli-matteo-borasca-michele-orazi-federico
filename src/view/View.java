package view;

import java.util.Map;
import java.util.Optional;

/**
 * 
 * Interface for a generic View.
 *
 */
public interface View {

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
     * @return an Optional of a Map containing the State selected and the number of tanks to add in it.
     * 
     */
    Optional<ListPair<<State, Integer>>> deployTanks();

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
    *                   Map with State selected by AI linked with the number of tanks to add in it.
    * 
    */
   void updateState(final Map<State, Integer> assignment);

   /**
    * 
    * Update the view after a battle.
    * 
    */
   void updateView();

   /**
    * 
    * If a player completed his objective close the Gameplay View and show another to celebrate the winner.
    * 
    */
   void showVictory();
}