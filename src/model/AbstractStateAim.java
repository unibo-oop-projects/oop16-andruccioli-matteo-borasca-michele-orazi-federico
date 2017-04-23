package model;

/**
 * 
 * Class that implements a behavior common to those aim which need to check
 *      number of states owned by the player.
 *
 */
public abstract class AbstractStateAim implements Aim {

    private final int numStates;
    private final PlayerInfo player;

    /**
     * @param numStates
     *          Number of states the player must own to win the game.
     * 
     * @param player
     *          player this aim has been assigned to.
     * 
     */
    public AbstractStateAim(final int numStates, final PlayerInfo player) {
        this.numStates = numStates;
        this.player = player;
    }

    @Override
    public abstract boolean aimAchieved();

    /**
     * 
     *@return whether or not the number of states controlled by the player is enough.
     *
     */
    public boolean checkNumStates() {
        return this.player.getStates().size() >= this.numStates ? true : false;
    }

}
