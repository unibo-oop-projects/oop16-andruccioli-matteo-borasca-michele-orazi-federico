package model.player;

import java.util.Set;

import model.Aim;
import model.region.Region;
import model.state.State;
import utils.enumerations.Color;
import utils.enumerations.ControlType;

/**
 * 
 * An interface that makes accessible the information of a Player.
 *
 */
public interface PlayerInfo {

    /**
     * @return The name of this Player.
     */
    String getName();

    /**
     * @return The Color associated to this Player.
     */
    Color getColor();

    /**
     * @return {@link ControlType}.AI if the player is controlled by AI, {@link ControlType}.HUMAN otherwise.
     */
    ControlType playerType();

    /**
     * @return a set of states occupied by the player
     */
    Set<State> getStates();

    /**
     * @return a set of regions occupied by the player
     */
    Set<Region> getRegions();

    /**
     * @return number of tanks still not deployed by the player during the
     *         "initialization" phase
     */
    int getTotalTanksToDeploy();

    /**
     * @return The Aim associated to this Player.
     */
    Aim getAim();
}
