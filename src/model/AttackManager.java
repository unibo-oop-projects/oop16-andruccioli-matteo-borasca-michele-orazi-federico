package model;

/**
 * 
 * Interface that manages the attack between two States.
 *
 */
public interface AttackManager {

    /**
     * 
     * @return
     *          The Instance of the AttackManager.
     * 
     */
    AttackManager getInstance();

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
    void attackStateCheck(State attacker, State defender, int nTanks) throws IllegalArgumentException;

    /**
     * method used to let the current player move some of his tanks from the
     * attacking state to another state.
     * 
     * @param nTanks
     *            number of thanks the attacker wants to move
     * 
     * @throws IllegalArgumentException
     *             if nTanks is not appropriate
     */

    void moveTanks(int nTanks) throws IllegalArgumentException;

}
