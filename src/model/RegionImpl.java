package model;

import java.util.HashSet;
import java.util.Set;

/**
 * 
 * class representing the concept of region.
 *
 */
public class RegionImpl implements Region {

    private final String name;
    private final int bonus;
    private final Set<State> associatedStates;

    /**
     * constructor for a region.
     * @param name
     *          the name of the region.
     * @param bonus
     *          n° of tanks gained at the beginning of each turn by the owner of the region. 
     * 
     */

    public RegionImpl(final String name, final int bonus) {
        super();
        this.name = name;
        this.bonus = bonus;
        this.associatedStates = new HashSet<>();
    }

    @Override
    public int getBonusTanks() {
        return this.bonus;
    }

    @Override
    public Set<State> getStates() {
        return this.associatedStates;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void addAssociatedState(final State state) {
        this.associatedStates.add(state);
    }

}
