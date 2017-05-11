package tests.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import model.AttackManager;
import model.exceptions.GameOverException;

/**
 * A class for testing {@link model.AttackManager}.
 */
public class TestAttackManager {

    private static final int SPAIN_INITIAL_TANKS = 5;
    /**
     * 
     */
    @Test
    public void atkMgrTest() {
        final TestFactory tf = new TestFactory();
        final AttackManager am = AttackManager.getInstance();
        am.init(tf.getPlayers());
        try {
            am.attackStateCheck(
                    tf.getStatesMap().get("Italy"),
                    tf.getStatesMap().get("Germany"), 3);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        try {
            am.evaluateResults();
        } catch (GameOverException e) {
            e.printStackTrace();
        }
        System.out.println("Conquered: " + am.hasConquered());
        if (am.hasConquered()) {
            assertEquals(tf.getPlayers().size(), 2);
            am.moveTanks(2);
            assertTrue(am.hasConquered());
            tf.getPlayers().getHead().getStates().contains(tf.getStatesMap().get("Germany"));
            assertEquals(tf.getStatesMap().get("Germany").getTanks(), SPAIN_INITIAL_TANKS);
            assertEquals(tf.getPlayers().getHead().getRegions().size(), 1);
            assertTrue(tf.getPlayers().getHead().getRegions().contains(tf.getStatesMap().get("Italy").getRegion()));
            assertEquals(tf.getPlayers().getHead().getBonusCardsList().size(), 1);
            tf.getPlayers().shift();
            try {
                am.attackStateCheck(
                        tf.getStatesMap().get("Cina"),
                        tf.getStatesMap().get("Japan"), 3);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            try {
                am.evaluateResults();
            } catch (GameOverException e) {
                e.printStackTrace();
            }
            System.out.println("Conquered: " + am.hasConquered());
            if (am.hasConquered()) {
                assertEquals(tf.getPlayers().getHead().getStates().size(), 2);
                assertEquals(tf.getPlayers().getHead().getRegions().size(), 1);
                assertEquals(tf.getStatesMap().get("Japan").getTanks(), 3);
                assertTrue(tf.getStatesMap().get("Japan").getPlayer().equals(tf.getPlayers().getHead()));
                assertEquals(tf.getPlayers().getHead().getBonusCardsList().size(), 1);
            } else {
                assertEquals(tf.getStatesMap().get("Cina").getTanks(), 4);
            }
        }
    }

}
