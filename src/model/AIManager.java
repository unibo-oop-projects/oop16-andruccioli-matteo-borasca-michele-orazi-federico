package model;

import java.util.List;

import model.exceptions.GameOverException;
import model.state.StateInfo;

/**
 * 
 * Class used to make the AI players take moves.
 *
 */
public final class AIManager implements AIManagerInterface {

    private static class AIManagerHolder {
        private static final AIManagerInterface SINGLETON = new AIManager();
    }

    private AIManager() {
    }

    /**
     * 
     * @return The instance of the AIManager.
     * 
     */
    public static AIManagerInterface getInstance() {
        return AIManagerHolder.SINGLETON;
    }

    @Override
    public List<StateInfo> deployTanks() throws GameOverException {
        return null;
    }

    @Override
    public void attack() throws GameOverException {

    }

    @Override
    public boolean moveTanks() throws GameOverException {
        return false;
    }

    @Override
    public boolean isAttackOver() {
        return false;
    }
}
