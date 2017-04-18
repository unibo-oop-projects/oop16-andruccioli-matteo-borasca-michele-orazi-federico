package model;

import java.util.List;

import javafx.util.Pair;

/**
 * 
 * Interface that manages the attack between two States.
 *
 */
public class AttackManager {

    private final int DEFENDING_TANKS = 3;
    private Player actualPlayer;
    private StateInfo defender;
    private StateInfo attacker;
    private int attackerTanks;
    private List<Pair<Integer, Integer>> lastDiceRoll;

    private static class AttackManagerHolder {
        private static final AttackManager SINGLETON = new AttackManager();
    }

    private AttackManager() {
    }

    /**
     * 
     * @return The instance of the AttackManager.
     * 
     */
    public static AttackManager getInstance() {
        return AttackManagerHolder.SINGLETON;
    }

    /**
     * method used to set attacker, defender and number of attacking tanks after
     * having checked these values validity.
     * 
     * @param attacker
     *            attacking state
     * 
     * 
     * @param defender
     *            defending state
     * 
     * @param nTanks
     *            number of thanks the attacker wants to attack with
     * 
     * @throws IllegalArgumentException
     *             if arguments are received in the wrong order (the first and
     *             the second state passed are supposed to be respectively
     *             suitable as attacker and defender ) or nTanks is not
     *             appropriate
     */
    public void attackStateCheck(final State attacker, final State defender, final int nTanks)
            throws IllegalArgumentException {

    }

    /**
     * Method used to let the current player move some of his tanks from the
     * attacking state to another state.
     * 
     * @param nTanks
     *            number of thanks the attacker wants to move
     * 
     * @throws IllegalArgumentException
     *             if nTanks is not appropriate
     */

    public void moveTanks(final int nTanks) throws IllegalArgumentException {

    }

    public List<Pair<Integer, Integer>> getDice() {
        return lastDiceRoll;
    }
}
