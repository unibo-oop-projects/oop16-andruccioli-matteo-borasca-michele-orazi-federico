package controller;

import java.io.IOException;
import java.util.List;

import org.apache.commons.lang3.tuple.Triple;

import model.GameLoader;
import model.Model;
import utils.enumerations.Color;
import utils.enumerations.ControlType;
import utils.enumerations.MapType;
import view.View;

/**
 * Manages the Model for: the creation of the basic structures of the game;
 * the assignment to each player the right number of States; the assignment to each State
 * of one initial tank. Manages also the View to represent the Model changes.
 */
public class Initializer extends Thread {

    private Model model;
    private View view;
    private List<Triple<String, Color, ControlType>> playersInfo;
    private MapType mapType;

    /**
     * Creates a new Initializer.
     * @param m
     *         the reference to the Model.
     * @param v
     *         the reference to the View.
     * @param playersInfo
     *         the references to the informations of players used to create 
     *         a list of {@link model.player.Player}.
     * @param mapType
     *               the chosen map type.
     */
    public Initializer(final Model m, final View v, final List<Triple<String, Color, ControlType>> playersInfo, final MapType mapType) {
        this.model = m;
        this.view = v;
        this.playersInfo = playersInfo;
        this.mapType = mapType;
    }

    @Override
    public void run() {
        try {
            ControllerFactory.getController().registerModel(GameLoader.getGameLoader().initGame(this.playersInfo, this.mapType));
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.view.setGameList(this.model.getPlayers(), this.model.getStates());
        this.view.updateStates();
        this.view.updateInfoPlayer();
        ControllerFactory.getController().startInitialDeploymentPhase();
    }

}
