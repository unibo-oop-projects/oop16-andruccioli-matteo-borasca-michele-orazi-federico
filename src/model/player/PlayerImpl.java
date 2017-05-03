package model.player;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import model.Aim;
import model.Bonus;
import model.BonusCard;
import model.region.Region;
import model.state.State;
import utils.enumerations.Color;
import utils.enumerations.ControlType;

/**
 * 
 * This class implements the concept of player, contains parameters which
 * describe resources the player owns in the very moment.
 *
 */

public class PlayerImpl implements Player {

    private static final long serialVersionUID = 7820730216855667873L;
    private final String name;
    private final Color color;
    private final ControlType controller;
    private final Set<State> statesConquered;
    private final Set<Region> regionsConquered;
    private int totalTanksToDeploy;
    private int tanksToDeploy;
    private Map<Bonus, List<BonusCard>> bonusCards;
    private Aim aim;

    /**
     * this is a constructor for an object of class player.
     * 
     * @param name
     *            player's name in the game
     * @param color
     *            color associated to the player
     * @param controlledByAI
     *            specifies if the player is controlled by a human being or by
     *            the AI
     * @param totalTanksToDeploy
     *            n° of tanks owned by the player when the game starts
     */
    public PlayerImpl(final String name, final Color color, final ControlType controlledByAI,
            final int totalTanksToDeploy) {
        super();
        this.name = name;
        this.color = color;
        this.controller = controlledByAI;
        this.statesConquered = new HashSet<>();
        this.regionsConquered = new HashSet<>();
        this.totalTanksToDeploy = totalTanksToDeploy;
        this.tanksToDeploy = 0;
        this.aim = null;
        this.bonusCards = new HashMap<>();
        for (final Bonus b : Bonus.values()) {
            this.bonusCards.put(b, new LinkedList<>());
        }
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    @Override
    public ControlType playerType() {
        return this.controller;
    }

    @Override
    public Set<State> getStates() {
        return new HashSet<>(this.statesConquered);
    }

    @Override
    public Set<Region> getRegions() {
        return new HashSet<>(this.regionsConquered);
    }

    @Override
    public int getTotalTanksToDeploy() {
        return this.totalTanksToDeploy;
    }

    @Override
    public void setTotalTanksToDeploy(final int nTanks) {
        this.totalTanksToDeploy = nTanks;
    }

    @Override
    public void decreaseTotalTanksToDeploy(final int nTanks) {
        this.totalTanksToDeploy -= nTanks;
    }

    @Override
    public int getTanksToDeploy() {
        return tanksToDeploy;
    }

    @Override
    public void resetTanksToDeploy() {
        this.tanksToDeploy = 0;
    }

    @Override
    public void addState(final State state) {
        this.statesConquered.add(state);
        state.setPlayer(this);
    }

    @Override
    public void removeState(final State state) {
        this.statesConquered.remove(state);
    }

    @Override
    public void addRegion(final Region region) {
        this.regionsConquered.add(region);
    }

    @Override
    public void removeRegion(final Region region) {
        this.regionsConquered.remove(region);
    }

    @Override
    public Aim getAim() {
        if (this.aim != null) {
            return this.aim;
        }
        throw new IllegalStateException();
    }

    @Override
    public void setAim(final Aim aim) {
        if (this.aim != null) {
            throw new IllegalStateException();
        } else {
            this.aim = aim;
        }

    }

    @Override
    public Map<Bonus, List<BonusCard>> getBonusCards() {
        final Map<Bonus, List<BonusCard>> tmp = new HashMap<>();
        for (final Bonus b : Bonus.values()) {
            tmp.put(b, new LinkedList<>(this.bonusCards.get(b)));
        }
        return tmp;
    }

    @Override
    public void addBonusCard(final BonusCard bonusCard) {
        this.bonusCards.get(bonusCard.getBonusType()).add(bonusCard);
    }

    @Override
    public List<BonusCard> getBonusCardsList() {
        final List<BonusCard> tmp = new LinkedList<>();
        for (final Bonus b : Bonus.values()) {
            tmp.addAll(this.bonusCards.get(b));
        }
        return tmp;
    }

    @Override
    public void removeCombo(final List<BonusCard> combo) {
        for (final BonusCard bc : combo) {
            this.bonusCards.get(bc.getBonusType()).remove(bc);
        }
    }

    @Override
    public void addTanksToDeploy(final int tanksToDeploy) {
        this.tanksToDeploy += tanksToDeploy;

    }

    @Override
    public void removeAllBonusCard() {
        if (!this.statesConquered.isEmpty()) {
            throw new IllegalStateException("player must have been defeated");
        }
        this.bonusCards = null;
    }

}
