package tests.model;

import java.util.ArrayList;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

import model.AIManager;
import model.DeployManager;

/**
 * A class for testing {@link model.AIManager}.
 */
public class TestAIManager {

    private final TestFactory tf = new TestFactory();
    private final AIManager ai = AIManager.getInstance();

    /**
     * Test.
     */
    @Test
    public void aiTest() {
        ai.init(tf.getPlayers(), tf.getStatesMap(), tf.getRegions());
        DeployManager.getInstance().init(tf.getPlayers());
        deployTest();
    }

    /**
     * DeployTest for AI.
     */
    public void deployTest() {
        DeployManager.getInstance().setTanksToDeploy();
        ai.deployTanks();
        assertEquals(tf.getStatesMap().get("Japan").getTanks(), 4);
    }
}
