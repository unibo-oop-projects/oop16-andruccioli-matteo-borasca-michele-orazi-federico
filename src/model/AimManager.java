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

    private final List<Set<Region>> definedAvailableRegion;
    private final List<Set<Region>> undefinedAvailableRegion;
    private final int defaultNumStates;
    private final int doubleGarrisonNumStates;
    private final List<Player> players;
    private static AimManager instance = null;
    private AimFactory af;

    private AimManager(final List<Set<Region>> definedAvailableRegion, final List<Set<Region>> undefinedAvailableRegion,
            final int defaultNumStates, final int doubleGarrisonNumStates, final List<Player> players) {
        super();
        this.definedAvailableRegion = definedAvailableRegion;
        this.undefinedAvailableRegion = undefinedAvailableRegion;
        this.defaultNumStates = defaultNumStates;
        this.doubleGarrisonNumStates = doubleGarrisonNumStates;
        this.players = players;

    }

    /**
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
     * @return The instance of the AimManager.
     *
     */
    public static AimManager getInstance(final List<Set<Region>> definedAvailableRegion,
            final List<Set<Region>> undefinedAvailableRegion, final int defaultNumStates,
            final int doubleGarrisonNumStates, final List<Player> players) {
        if (instance == null) {
            instance = new AimManager(definedAvailableRegion, undefinedAvailableRegion, defaultNumStates,
                    doubleGarrisonNumStates, players);
        }
        instance.assignAimFactory();
        return instance;
    }

    private void assignAimFactory() {
        if (this.instance.af == null) {
            this.instance.af = new AimFactoryImpl(this.instance.definedAvailableRegion,
                    this.instance.undefinedAvailableRegion, this.instance.defaultNumStates,
                    this.instance.doubleGarrisonNumStates);
        }
    }

    /**
     * 
     * This method assigns a random drawn aim to each player.
     *
     */
    public void assignAim() {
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
