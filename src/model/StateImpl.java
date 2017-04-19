package model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/**
 * class representing the concept of State.
 */
public class StateImpl implements State {

    private static final int MINIMUM_NUM_OF_TANKS = 1;
    private final String name;
    private int nTanks;
    private final Region associatedRegion;
    private Optional<Player> owner;
    private final Set<State> neighbouringStates;

    /**
     * constructor for a state.
     * @param name
     *      name of the state
     * @param associatedRegion
     *      reference to the region associated with this state
     */
    public StateImpl(final String name, final Region associatedRegion) {
        this.name = name;
        this.nTanks = 0;
        this.associatedRegion = associatedRegion;
        this.owner = Optional.empty();
        this.neighbouringStates = new HashSet<>();
    }

    @Override
    public int getTanks() {
        return this.nTanks;
    }

    @Override
    public Player getPlayer() {
        return this.owner.get();
    }

    @Override
    public void addTanks(final int nTanks) {
        this.nTanks += nTanks;
    }

    @Override
    public void destroyTanks(final int nTanks) {
        this.nTanks -= nTanks;
    }

    @Override
    public void moveTanks(final State destination, final int nTanks) {
        this.nTanks -= nTanks;
        destination.addTanks(nTanks);
    }

    @Override
    public Set<State> getNeighbouringStates() {
        return this.neighbouringStates;
    }

    @Override
    public Region getRegion() {
        return this.associatedRegion;
    }

    @Override
    public void addNeighbouringState(final State state) {
        this.neighbouringStates.add(state);
    }

    /**
     * sets a new owner for the state.
     * @param player
     *          the new owner of the state
     */
    public void setPlayer(final Player player) {
        this.owner = Optional.of(player); 
    }

    /**
     *@return n° of available tanks.
     */
    public int availableTanks() { 
        return (this.nTanks - MINIMUM_NUM_OF_TANKS);
    }



    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public State forwarder() {
        return this;
    }

}
