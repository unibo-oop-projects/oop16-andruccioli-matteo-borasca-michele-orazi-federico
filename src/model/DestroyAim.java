package model;

import java.util.Optional;

import model.player.PlayerInfo;
import utils.enumerations.Color;
/**
 * 
 *This Class models the concept of a DestroyAim. 
 *  This aim consists in dealing the fatal blow to a designed player or
 *       conquering a certain amount of states if this first aim is not available.
 *
 */
public class DestroyAim extends AbstractStateAim {

    private boolean secondAimEnabled;
    private final Color enemy;
    private Optional<PlayerInfo> lastDefeated;

    /**
     * @param numStates
     *          Number of states the player must own to win the game.
     * 
     * @param player
     *          player this aim has been assigned to.
     *
     * @param enemy
     *          color that identifies the enemy player.
     * 
     */
    public DestroyAim(final int numStates, final PlayerInfo player, final Color enemy) {
        super(numStates, player, AimLabel.DA);
        this.enemy = enemy;
        this.lastDefeated = Optional.empty();
        if (player.getColor().equals(enemy)) {
            secondAimEnabled = true;
        } else {
            secondAimEnabled = false;
        }
    }

    /**
     * 
     *Enables the second aim.
     *
     */
    public void switchAim() {
        this.secondAimEnabled = true;
    }

    /**
     * 
     *@return color that identifies the player to defeat.
     *
     */
    public Color getEnemy() {
        return enemy;
    }

    /**
     * @param lastDefeated
     *           lastDefeated must be updated before any call of method "aimAchieved" .
     *
     */
    public void setLastDefeated(final PlayerInfo lastDefeated) {
        this.lastDefeated = Optional.of(lastDefeated);
    }

    @Override
    public boolean aimAchieved() {
        if (this.secondAimEnabled) {
            return checkNumStates();
        } else if (this.lastDefeated.isPresent()) {
            if (this.enemy.equals(this.lastDefeated.get().getColor())) {
                return true;
            }
            this.lastDefeated = Optional.empty();
        }
        return false;

    }

}
