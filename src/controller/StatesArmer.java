package controller;

import model.Model;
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
        while (!this.model.getDeployManager().isDeploymentPhaseFinished()) {
            this.model.getDeployManager().setTanksToDeploy();
            if (this.model.getActualPlayer().isAI()) {
              //The actual player is a AI.
                this.view.updateStates(this.model.getAIManager().deployTanks());
            } else { //The actual player is a normal user.
                this.view.deployTanks();
                this.pause();
            }
            this.model.shiftPlayer();
            this.view.updateInfoPlayer();
        }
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
