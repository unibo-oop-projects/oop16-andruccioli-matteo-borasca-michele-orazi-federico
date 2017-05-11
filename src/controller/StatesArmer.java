package controller;

import model.Model;
import model.exceptions.GameOverException;
import utils.enumerations.Status;
import view.View;

/**
 * Manages the deployment of the pre-game tanks.
 * Manages Model and View depending on the choices made.
 */
public class StatesArmer extends Thread {

    private Model model;
    private View view;

    /**
     * Creates a new StatesArmer.
     * @param m
     *         the reference to the Model.
     * @param v
     *         the reference to the View.
     */
    public StatesArmer(final Model m, final View v) {
        this.model = m;
        this.view = v;
    }

    @Override
    public void run() {
        this.setName("StatesArmer");
        this.model.getDeployManager().setTanksToDeploy();
        do {
            switch (this.model.getActualPlayer().playerType()) {
                case AI:
                    try {
                        this.view.updateStates(this.model.getAIManager().deployTanks());
                    } catch (GameOverException e) {
                        this.view.showVictory();
                    }
                    break;
                case HUMAN:
                    this.view.deployTanks();
                    this.pause();
                    this.view.updateStates();
                    break;
                default:
            }
            this.model.shiftPlayer();
            this.view.updateInfoPlayer();
            this.model.getDeployManager().setTanksToDeploy();
        } while (!this.model.getDeployManager().isDeploymentPhaseFinished());
        StatusManager.getStatusManager().setGameStatus(Status.DEPLOYMENT);
        this.model.reorganize();
        this.view.deployPhaseFinished();
    }

    private void pause() {
        try {
            ControllerFactory.getController().getSemaphore().acquire();
        } catch (InterruptedException e) { }
    }

}
