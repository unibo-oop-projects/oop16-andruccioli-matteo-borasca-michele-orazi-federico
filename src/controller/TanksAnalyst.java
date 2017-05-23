package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.util.Pair;
import model.Model;
import model.exceptions.GameOverException;
import model.state.StateInfo;
import view.View;

/**
 * Checks that the choices made by the user during the deployment of his tanks are correct.
 * A user can deploy his tanks only in his States and the number of tanks deployed must be
 * the right number.
 */
public class TanksAnalyst extends Thread {

    private final Model model;
    private final View view;
    private final List<Pair<StateInfo, Integer>> choice;

    /**
     * Creates a new TanksAnalyst.
     * @param m
     *         the reference to the Model.
     * @param v
     *         the reference to the View.
     * @param choice
     *         the choice made by the user. It's represented by a list of States where each one 
     *         is associated with the number of tanks deployed there.
     */
    public TanksAnalyst(final Model m, final View v, final List<Pair<StateInfo, Integer>> choice) {
        this.model = m;
        this.view = v;
        this.choice = choice;
        this.setName("TanksAnalyst");
    }

    @Override
    public void run() {
        try {
            this.model.getDeployManager().assignmentCheck(this.choice.stream()
                                                          .map(e -> new Pair<model.state.State, Integer>(e.getKey().forwarder(), e.getValue()))
                                                          .collect(Collectors.toCollection(ArrayList::new)));
            this.awake();
        } catch (IllegalArgumentException e) {
            this.view.revertAction();
            this.view.printError(e.getMessage());
        } catch (GameOverException e) {
            this.view.showVictory();
        }
    }

    private void awake() {
        ControllerFactory.getController().getSemaphore().release();
    }

}
