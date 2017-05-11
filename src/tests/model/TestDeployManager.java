package tests.model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;

import javafx.util.Pair;
import model.DeployManager;
import model.exceptions.GameOverException;
import model.player.Player;
import model.state.State;

/**
 * A class for testing {@link model.DeployManager}.
 */
public class TestDeployManager {

    private static final int NUMBER_OF_TANKS_AFTER_DEPLOYMENT = 26;
    private static final int NUMBER_OF_TANKS_AFTER_MOVEMENT = 13;
    private static final int NUMBER_OF_TANKS_GERMANY = 21;
    private static final int NUMBER_OF_TANKS_SPAIN = 18;
    private static final String ITALY = "Italy";

    /**
     * 
     */
    @Test
    public void deployMgrTest() {
        final TestFactory tf = new TestFactory();
        final DeployManager dm = DeployManager.getInstance();
        dm.init(tf.getPlayers());
        while (!dm.isDeploymentPhaseFinished()) {
            dm.setTanksToDeploy();
            final List<Pair<State, Integer>> choice1 = new ArrayList<>(
                    Arrays.asList(new Pair<State, Integer>(tf.getStatesMap().get(ITALY), tf.getStatesMap().get(ITALY).getPlayer().getTanksToDeploy())));
            try {
                dm.assignmentCheck(choice1);
            } catch (IllegalArgumentException | GameOverException e) {
                e.printStackTrace();
            }
            choice1.clear();
            tf.getPlayers().shift();
            dm.setTanksToDeploy();
            final List<Pair<State, Integer>> choice2 = new ArrayList<>(
                    Arrays.asList(new Pair<State, Integer>(tf.getStatesMap().get("Germany"), tf.getStatesMap().get("Germany").getPlayer().getTanksToDeploy())));
            try {
                dm.assignmentCheck(choice2);
            } catch (IllegalArgumentException | GameOverException e) {
                e.printStackTrace();
            }
            choice2.clear();
            tf.getPlayers().shift();
            dm.setTanksToDeploy();
            final List<Pair<State, Integer>> choice3 = new ArrayList<>(
                    Arrays.asList(new Pair<State, Integer>(tf.getStatesMap().get("Cina"), tf.getStatesMap().get("Cina").getPlayer().getTanksToDeploy())));
            try {
                dm.assignmentCheck(choice3);
            } catch (IllegalArgumentException | GameOverException e) {
                e.printStackTrace();
            }
            choice3.clear();
            tf.getPlayers().shift();
        }
        for (final Player p : tf.getPlayers()) {
            assertEquals(p.getTanksToDeploy(), 0);
            assertEquals(p.getTotalTanksToDeploy(), 0);
        }
        assertEquals(tf.getStatesMap().get(ITALY).getTanks(), NUMBER_OF_TANKS_AFTER_DEPLOYMENT);
        assertEquals(tf.getStatesMap().get("Germany").getTanks(), NUMBER_OF_TANKS_GERMANY);
        assertEquals(tf.getStatesMap().get("Cina").getTanks(), NUMBER_OF_TANKS_AFTER_DEPLOYMENT);

        try {
            dm.movementStateCheck(tf.getStatesMap().get(ITALY), tf.getStatesMap().get("Spain"), NUMBER_OF_TANKS_AFTER_MOVEMENT);
        } catch (IllegalArgumentException | GameOverException e) {
            e.printStackTrace();
        }
        assertEquals(tf.getStatesMap().get(ITALY).getTanks(), NUMBER_OF_TANKS_AFTER_MOVEMENT);
        assertEquals(tf.getStatesMap().get("Spain").getTanks(), NUMBER_OF_TANKS_SPAIN);

    }

}
