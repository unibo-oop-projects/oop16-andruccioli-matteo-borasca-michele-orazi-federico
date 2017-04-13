package model;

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
     * @param associatedStates
     *          states of which the region consists 
     * 
     */

    public RegionImpl(final String name, final int bonus, final Set<State> associatedStates) {
        super();
        this.name = name;
        this.bonus = bonus;
        this.associatedStates = associatedStates;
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
}
