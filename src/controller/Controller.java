package controller;

import java.util.List;
import java.util.concurrent.Semaphore;
import javafx.util.Pair;
import model.Model;
import model.State;
import view.View;

/**
 * Interface for a generic Controller.
 *
 */
public interface Controller {

    /**
     * Starts the {@link TankAnalyst} thread that checks correctness of the choice.
     * 
     * @param choice
     *        specifies the choice made by the user: it consists of the States, where the deployment is done, 
     *        associated with their own number of tanks deployed.
     */
    void checkDeployment(List<Pair<State, Integer>> choice);

    /**
     * Starts the {@link StateAnalyst} thread that checks correctness of the choice.
     * 
     * @param striker
     *               the {@link State} owned by the striker.
     * @param defender
     *               the {@link State} owned by the defender.
     * @param tanksNumber
     *               the number of tanks used for the attack.
     */
    void checkStates(State striker, State defender, int tanksNumber);

    /**
     * Manages the end of the turn.
     */
    void endTurn();

    /**
     * Gets the current {@link Status} of the game.
     * @return the current {@link Status} of the game.
     */
    Status getGameStatus();

    /**
     * Starts the {@link Initializer} thread that initializes the game.
     * @param players
     *               the players to be inserted.
     */
    void initialization(List<String> players);

    /**
     * Starts the {@link BattleManager} thread that starts the battle.
     */
    void initBattle();

    /**
     * Registers a new model to be controlled.
     * If a new model is recorded while another model already exits, the second model will overwrite the first.
     * 
     * @param model
     *             represents the model to be registered.
     */
    void registerModel(Model model);

    /**
     * Registers a new view to be controlled (pattern Observer).
     * If a new view is recorded while another view already exits, the second view will overwrite the first.
     * 
     * @param view
     *            represents the view to be registered.
     */
    void registerView(View view);

    /**
     * Moves the number of tanks specified.
     * 
     * @param tanksNumber
     *                  represents the number of tanks to be moved.
     */
    void tanksToMove(int tanksNumber);

    /**
     * Moves the number of tanks specified form a source to a destination.
     * 
     * @param from
     *            represents the source.
     * @param where
     *            represents the destination.
     * @param tanksNumber
     *            represents the number of tanks to be moved.
     */
    void tanksToMove(State from, State where, int tanksNumber);

    /**
     * Return a semaphore used for the synchronization of threads. 
     * @return the semaphore.
     */
    Semaphore getSemaphore();
}
