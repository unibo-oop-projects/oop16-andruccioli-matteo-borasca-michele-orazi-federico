package model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hamcrest.core.IsInstanceOf;

import utils.CircularList;

/**
 * 
 * Class used to assign Aim and check achievement.
 *
 */
public final class AimManager {

    private List<Player> players;
    private static AimManager instance;
    private boolean initCalled;
    private AimFactory af;

    private AimManager() {
        this.initCalled = false;
    }

    /**
     * 
     * @return The instance of the AimManager.
     * 
     */
    public static AimManager getInstance() {
        if (instance == null) {
            instance = new AimManager();
        }
        return instance;
    }

    /**
     *
     * This method initializes the field af and must be called just once.
     * 
     * @param definedAvailableRegion
     *            a collection containing the available sets of Region for the
     *            Aim "DefinedConquerAim"
     *
     * @param undefinedAvailableRegion
     *            a collection containing the available sets of Region for the
     *            Aim "UndefinedConquerAim"
     * 
     * @param defaultNumStates
     *            number of states required by DestroyAim and StateAim
     * 
     * 
     * @param doubleGarrisonNumStates
     *            number of states required by DoubleGarrisonAim
     * 
     * @param players
     *            the list of players
     * 
     *
     *
     */
    public void init(final List<Set<Region>> definedAvailableRegion, final List<Set<Region>> undefinedAvailableRegion,
            final int defaultNumStates, final int doubleGarrisonNumStates, final List<Player> players) {
        if (!this.initCalled) {
            this.initCalled = true;
            this.players = players;
            this.instance.af = new AimFactoryImpl(definedAvailableRegion, undefinedAvailableRegion, defaultNumStates,
                    doubleGarrisonNumStates);
            assignAim();
        }

    }

    /**
     * 
     * This method assigns a random drawn aim to each player.
     *
     */
    private void assignAim() {
        for (Player p : this.players) {
            p.setAim(this.af.assignAim(p));
        }
    }

    /**
     * 
     * This method check if the current player has an aim of type
     * {@link AimLabel}.DGA if that's the case, it check if the current player
     * won.
     * 
     * @return whether the player achieved his aim or not.
     *
     */
    public boolean checkWin() {
        if (!this.initCalled){
            throw new IllegalStateException("init method must be called before");
        }
        if (this.players.get(0).getAim().getType() == AimLabel.DGA) {
            return this.players.get(0).getAim().aimAchieved() ? true : false;
        }
        return false;
    }

    /**
     * 
     * This method check if the current player has achieved his aim in the last
     * battle. if needed the method also updates the aims of other players.
     * 
     * @param p
     *            last player defeated
     * 
     * 
     * @return whether the player achieved his aim or not.
     *
     */
    public boolean checkWin(final Player p) {
        if (!this.initCalled){
            throw new IllegalStateException("init method must be called before");
        }
        if (p.getStates().size() == 0) {
            if (this.players.get(0).getAim() instanceof DestroyAim) {
                ((DestroyAim) this.players.get(0).getAim()).setLastDefeated(p);
                if (this.players.get(0).getAim().aimAchieved()) {
                    return true;
                }
            }
            for (Player other : this.players) {
                if (other.getAim() instanceof DestroyAim) {
                    if (((DestroyAim) other.getAim()).getEnemy() == p.getColor()) {
                        ((DestroyAim) other.getAim()).switchAim();
                    }
                }
            }
        }

        return this.players.get(0).getAim().aimAchieved() ? true : false;
    }

}
