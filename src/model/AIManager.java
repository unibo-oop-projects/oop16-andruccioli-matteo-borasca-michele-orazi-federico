package model;

import java.util.List;

import javafx.util.Pair;
import model.exceptions.GameOverException;
import model.state.StateInfo;

/**
 * 
 * Class used to make the AI players take moves.
 *
 */
public final class AIManager {

    private static class AIManagerHolder {
        private static final AIManager SINGLETON = new AIManager();
    }

    private AIManager() {
    }

    /**
     * 
     * @return The instance of the AIManager.
     * 
     */
    public static AIManager getInstance() {
        return AIManagerHolder.SINGLETON;
    }

    /**
     * Method that deploy the tanks for AI players.
     * 
     * @throws GameOverException
     *             if the player has won the game.
     * 
     * @return The combination of State-Amount of tanks that player made.
     */
    public List<Pair<StateInfo, Integer>> deployTanks() throws GameOverException {
        return null;
    }

    /**
     * Method used for AI players to attack.
     * 
     * @throws GameOverException
     *             if the player has won the game.
     */
    public void attack() throws GameOverException {

    }

    /**
     * Method used for AI players to move tanks.
     * 
     * @throws GameOverException
     *             if the player has won the game.
     * 
     * @return True if a movement is done.
     */
    public boolean moveTanks() throws GameOverException {
        return false;
    }

    /**
     * Method that check if the AI player has finished to attack in that turn.
     * 
     * @return True if AI has finished to attack.
     * 
     */
    public boolean isAttackOver() {
        return false;
    }
}
