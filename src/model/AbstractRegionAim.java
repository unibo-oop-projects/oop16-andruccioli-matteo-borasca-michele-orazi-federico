package model;

import java.util.Set;

/**
 * 
 * Class that implements a behavior common to those aim which need to check
 *      whether or not some regions are owned by the player.
 *
 */
public abstract class AbstractRegionAim implements Aim {

    private final Set<Region> regions;
    private final PlayerInfo player;

    /**
     * @param regions
     *          regions the player must own to win the game.
     * 
     * @param player
     *          player this aim has been assigned to.
     * 
     */
    public AbstractRegionAim(final Set<Region> regions, final PlayerInfo player) {
        this.regions = regions;
        this.player = player;
    }

    @Override
    public abstract boolean aimAchieved();

    /**
     * 
     *@return whether or not the regions are controlled by the player.
     *
     */
    public boolean checkRegions() {
        return this.player.getRegions().containsAll(this.regions) ? true : false;
    }

}
