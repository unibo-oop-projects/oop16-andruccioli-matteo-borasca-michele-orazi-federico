package model;

import java.util.Set;

/**
 * 
 * The interface models a Region that is formed by a set of States.
 *
 */
public interface Region {

    /**
     * 
     * @return The number of bonus tanks for this region.
     * 
     */
    int getBonusTanks();

    /**
     * 
     * @return The color that is associated to this region.
     * 
     */
    Color getColor();

    /**
     * 
     * @return The set of States that forms the Region.
     * 
     */
    Set<State> getStates();

}
