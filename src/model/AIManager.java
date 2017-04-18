package model;

import java.util.List;
import javafx.util.Pair;

/**
 * 
 * Interface used to make the AI players take moves.
 *
 */
public interface AIManager {

    /**
     * 
     * @return
     *          Returns the instance of the AIManager.
     * 
     */
    AIManager getInstance();
    /**
     * Method that deploy the tanks for AI players.
     * 
     * @return The combination of State-Amount of tanks that player made.
     */
    List<Pair<StateInfo, Integer>> deployTanks();

    /**
     * Method used for AI players to attack.
     */
    void attack();

    /**
     * Method used for AI players to move tanks.
     * 
     * @return True if a movement is done.
     */
    boolean moveTanks();

    /**
     * Method that check if the AI player has finished to attack in that turn.
     * 
     * @return True if AI has finished to attack.
     * 
     */
    boolean isAttackOver();
}
