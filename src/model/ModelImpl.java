package model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

import model.player.Player;
import model.player.PlayerInfo;
import model.region.Region;
import model.state.State;
import model.state.StateInfo;
import utils.CircularList;

/**
 * Implementation of {@linkplain Model} interface.
 */
public class ModelImpl implements Model {

    private CircularList<Player> players;
    private Set<State> states;
    private Set<Region> regions;
    private Player actualPlayer;

    /**
     * Creates a ModelImpl object.
     * @param players
     *              the players list.
     * @param states
     *              the states set.
     * @param regions
     *              the regions set.
     */
    public ModelImpl(final CircularList<Player> players, final Set<State> states, final Set<Region> regions) {
        this.players = players;
        this.states = states;
        this.regions = regions;
        this.actualPlayer = this.players.getHead();
    }

    @Override
    public void reorganize() {
        this.players.setHead(0);
        this.actualPlayer = this.players.getHead();
    }

    @Override
    public void shiftPlayer() {
        this.players.shift();
        this.actualPlayer = this.players.getHead();
    }

    @Override
    public CircularList<? extends PlayerInfo> getPlayers() {
        return this.players;
    }

    @Override
    public Set<? extends StateInfo> getStates() {
        return this.states;
    }

    @Override
    public AttackManager getAttackManager() {
        return AttackManager.getInstance();
    }

    @Override
    public AIManager getAIManager() {
        return AIManager.getInstance();
    }

    @Override
    public DeployManager getDeployManager() {
        return DeployManager.getInstance();
    }

    @Override
    public PlayerInfo getActualPlayer() {
        return this.actualPlayer;
    }

    @Override
    public void autoSave() {
        CareMementoTaker.getInstance().addMemento(new ModelMemento(this.players, this.states, 
                this.regions, BonusCardManager.getInstance().getDeck()));
    }

    @Override
    //CHECKSTYLE:OFF:checkstyle:final
    //Warning suppression motivation: CheckStyle marks fileName with a warning saying that it must be final.
    //This is not possible because there is a change of the value of fileName in a particular case.
    public void saveOnFile(String fileName) {
        if (fileName == null || fileName.equals("")) {
            fileName = new SimpleDateFormat("yyyyMMdd-hhmmss'.rsk'").format(new Date());
        }
        this.autoSave();
        LoadingManager.getInstance().saveGame(CareMementoTaker.getInstance().getMemento(), fileName);
    }

    @Override
    public void resetGame() {
        GameLoader.getGameLoader().gameClosed();
        AimManager.getInstance().resetInitCalled();
        BonusCardManager.getInstance().resetInitCalled();
        AttackManager.getInstance().clear();
        DeployManager.getInstance().clear();
    }

}
