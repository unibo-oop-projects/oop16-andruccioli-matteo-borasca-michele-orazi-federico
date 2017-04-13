package model;

import java.util.HashSet;
import java.util.Set;

/**
 * 
 * This class implements the concept of player, contains parameters which
 * describe resources the player owns in the very moment.
 *
 */

public class PlayerImpl implements Player {
    private final String name;
    private final Color color;
    private boolean controlledByAI;
    private Set<State> statesConquered;
    private Set<Region> regionsConquered;
    private int totalTanksToDeploy;
    private int tanksToDeploy;
    /**
     * this is a constructor for an object of class player.
     * @param name
     *         player's name in the game
     * @param color
     *          color associated to the player
     * @param controlledByAI
     *          specifies if the player is controlled by a human being or by the AI
     * @param statesConquered
     *          specifies the set of States owned by the player when the game starts
     * @param totalTanksToDeploy
     *          n° of tanks owned by the player when the game starts
     */
    public PlayerImpl(final String name, final Color color, final boolean controlledByAI,
            final Set<State> statesConquered, final int totalTanksToDeploy) {
        super();
        this.name = name;
        this.color = color;
        this.controlledByAI = controlledByAI;
        this.statesConquered = statesConquered;
        this.regionsConquered = new HashSet<>();
        this.totalTanksToDeploy = totalTanksToDeploy;
        this.tanksToDeploy = 0;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    @Override
    public boolean isAI() {
        return this.controlledByAI;
    }

    @Override
    public Set<State> getStates() {
        return this.statesConquered;
    }

    @Override
    public Set<Region> getRegions() {
        return this.regionsConquered;
    }

    @Override
    public int getTotalTanksToDeploy() {
        return this.totalTanksToDeploy;
    }

    @Override
    public void setTotalTanksToDeploy(final int nTanks) {
        this.totalTanksToDeploy = nTanks;
    }

    /**
     * this method decreases value of field "TotalTanksToDeploy" 
     *      of an amount of tanks equals to nTank.
     * @param nTanks
     *      amount of tanks deployed
     */
    public void decreaseTotalTanksToDeploy(final int nTanks) {
        this.totalTanksToDeploy -= nTanks;
    }
    /**
     *@return amount of tanks which can be deployed this turn
     */
    public int getTanksToDeploy() {
        return tanksToDeploy;
    }
    /**
     * this method sets amount of tanks player must deploy at the beginning of his turn.
     * @param tanksToDeploy
     *      amount of tanks available
     */
    public void setTanksToDeploy(final int tanksToDeploy) {
        this.tanksToDeploy = tanksToDeploy;
    }
    /**
     * this method sets amount of tanks player must deploy at the beginning of his turn at 0.
     */
    public void resetTanksToDeploy() {
        this.tanksToDeploy = 0;
    }
    /**
     * this method adds a state to the list of player's dominions.
     * @param state
     *      last state conquered by the player
     */
    public void addState(final State state) {
        this.statesConquered.add(state);
    }
    /**
     * this method removes a state from the list of player's dominions.
     * @param state
     *      last state lost by the player
     */
    public void removeState(final State state) {
        this.statesConquered.remove(state);
    }
    /**
     * this method adds a region to the list of regions totally conquered by the player.
     * @param region
     *      last region totally conquered by the player
     */
    public void addRegion(final Region region) {
        this.regionsConquered.add(region);
    }
    /**
     * this method removes a region from the list of regions totally conquered by the player.
     * @param region
     *      a region which belongs no more to this player
     */
    public void removeRegion(final Region region) {
        this.regionsConquered.remove(region);
    }

}
