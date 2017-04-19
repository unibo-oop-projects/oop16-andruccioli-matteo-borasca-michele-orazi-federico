package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import javafx.util.Pair;
import model.exceptions.GameOverException;
import utils.CircularList;
import utils.CircularListImpl;

/**
 * 
 * Interface that manages the attack between two States.
 *
 */
public final class AttackManager {

    private static final int DEFAULT_DEFENDING_TANKS = 3;
    private static final int MAX_NUMBER_OF_ROLLS = 3;
    private static final int DICE_FACES = 6;
    private State defender;
    private State attacker;
    private int attackerTanks;
    private int defenderTanks;
    private boolean conquered;
    private static Random rnd = new Random();
    private final List<Pair<Integer, Integer>> lastDiceRoll;
    private CircularList<Player> players;

    private static class AttackManagerHolder {
        private static final AttackManager SINGLETON = new AttackManager();
    }

    private AttackManager() {
        this.lastDiceRoll = new ArrayList<>();
        this.players = new CircularListImpl<>();
        this.conquered = false;
    }

    /**
     * 
     * @return The instance of the AttackManager.
     * 
     */
    public static AttackManager getInstance() {
        return AttackManagerHolder.SINGLETON;
    }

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
    public void attackStateCheck(final State attacker, final State defender, final int nTanks)
            throws IllegalArgumentException {
        if (!attacker.getPlayer().equals(this.players.getHead()) 
            && !attacker.getNeighbouringStates().contains(defender)
            && !defender.getPlayer().equals(this.players.getHead())
            && (attacker.getTanks() <= nTanks)
            && !(nTanks <= 3 && nTanks > 0)
            && attacker.getTanks() == 1) {
                throw new IllegalArgumentException("Invalid arguments.");
        } else {
            reset();
            this.attacker = attacker;
            this.defender = defender;
            this.attackerTanks = nTanks;
            this.defenderTanks = getMaximumDefendingTanks();
            evaluateAttack();
        }
    }

    /**
     * Method used to let the current player move some of his tanks from the
     * attacking state to another state.
     * 
     * @param nTanks
     *            number of thanks the attacker wants to move
     * 
     * @throws IllegalArgumentException
     *             if nTanks is not appropriate
     */

    public void moveTanks(final int nTanks) throws IllegalArgumentException {
        if (nTanks >= attacker.getTanks()) {
            throw new IllegalArgumentException("Not enough tanks.");
        } else {
            attacker.destroyTanks(nTanks);
            defender.addTanks(nTanks);
            this.conquered = false;
        }
    }

    /**
     * 
     * @return The last attack dice rolled.
     */
    public List<Pair<Integer, Integer>> getDice() {
        return this.lastDiceRoll;
    }

    /**
     * 
     * @return
     *          true if in the last attack there was a conquer.
     */
    public boolean hasConquered() {
        return this.conquered;
    }

    /**
     * 
     * Method used to set the list of Players.
     * 
     * @param players
     *          list of the players of the game.
     * 
     */
    protected void setPlayers(final CircularList<Player> players) {
        if (isPlayerSet()) {
            this.players = players;
        }
    }

    /**
     * 
     * @return True if the player list is empty.
     */
    protected boolean isPlayerSet() {
        return this.players.isEmpty();
    }

    /*
     * Calcola il risultato dell'attacco, crea due liste dove verranno salvati i dadi dell'attaccante e del difensore, 
     * riempe queste liste con numeri casuali a seconda di quanti sono i carri attaccanti e difensori, nel caso il 
     * numero di carri tra difensori e attaccanti non sia uguale aggiunge nei dadi mancanti 0 che è da considerarsi
     * come se il dado non fosse mai stato tirato.
     * Poi ordina queste liste di dadi per facilitare il confronto in seguito. Aggiunge alla lista 
     * List<Pair<Integer, Integer>> lastDiceRoll i risultati dei dadi già accoppiati, dopo di chè chiama il metodo 
     * per confrontare i risultati.
     * Poi si controlla se lo stato difensore è stato conquistato, in caso positivo si gestisce la conquista. 
     */
    private void evaluateAttack() {
        List<Integer> attackerDice = new ArrayList<>(), defenderDice = new ArrayList<>();
        for (int i = 0; i < MAX_NUMBER_OF_ROLLS; i++) {
            if (i <= attackerTanks) {
                attackerDice.add(rollDice());
            } else {
                attackerDice.add(0);
            }
            if (i <= defenderTanks) {
                defenderDice.add(rollDice());
            } else {
                defenderDice.add(0);
            }
        }
        Collections.sort(attackerDice);
        Collections.sort(defenderDice);
        for (int i = 0; i < MAX_NUMBER_OF_ROLLS; i++) {
            this.lastDiceRoll.add(new Pair<Integer, Integer>(attackerDice.get(i), defenderDice.get(i)));
        }
        diceComparison();
        if (this.defender.getTanks() == 0) {
            conquerState();
        }
    }

    /*
     * Lancia un dado e restituisce il risultato.
     */
    private int rollDice() {
        return AttackManager.rnd.nextInt(DICE_FACES) + 1;
    }

    /*
     * Serve per calcolare il numero massimo con cui può difendere il difensore, ad esempio
     * se lo stato difensore ha 3 o più carri difenderà con quanto specificato in DEFAULT_DEFENDING_TANKS,
     * altrimenti difenderà con il totale dei carri armati rimasti su quello stato.
     */
    private int getMaximumDefendingTanks() {
        if (this.defender.getTanks() >= DEFAULT_DEFENDING_TANKS) {
            return DEFAULT_DEFENDING_TANKS;
        }
        return this.defender.getTanks();
    }

    /*
     * Fa il confronto tra i dadi attaccanti e difensori salvati in this.lastDiceRoll, a seconda del risultato
     * distrugge un carro dell'attaccante o del difensore.
     */
    private void diceComparison() {
        for (Pair<Integer, Integer> p : this.lastDiceRoll) {
            if (p.getKey() <= p.getValue() && p.getKey() != 0 && p.getValue() != 0) {
                this.attacker.destroyTanks(1);
            } else if (p.getKey() > p.getValue() && p.getKey() != 0 && p.getValue() != 0) {
                this.defender.destroyTanks(1);
            }
        }
    }

    /*
     * Il metodo gestisce la conquista di uno stato. 
     * Toglie prima lo stato difensore dal set di stati del giocatore, poi l'aggiunge al giocatore attaccante
     * e poi effettua lo spostamento dei carri che hanno attaccato nello stato appena conquistato, setta la flag di conquista a true
     * e infine controlla se il giocatore ha perso perché non ha più stati.
     */
    private void conquerState() throws GameOverException {
        this.defender.getPlayer().getStates().remove(this.defender);
        this.attacker.getPlayer().getStates().add(this.defender);
        this.attacker.moveTanks(this.defender, this.attackerTanks);
        this.conquered = true;
        if (this.defender.getPlayer().getStates().isEmpty()) {
            playerConquered();
        }
        if (/*player.aimAchieved()*/AttackManager.rnd.nextInt(MAX_NUMBER_OF_ROLLS) == DICE_FACES) {
            throw new GameOverException(this.players.getHead().getName());
        }
    }

    /*
     * Resetta alcune variabili del singleton in modo che in altre chiamate non ci siano errori.
     */
    private void reset() {
        this.conquered = false;
        this.lastDiceRoll.clear();
    }

    /*
     * Gestisce la sconfitta di un giocatore, prima rimuovendolo dalla lista di players, poi effettuando il passaggio delle carte 
     * (se ne aveva) e infine controlla che un giocatore non aveva come missione quella di distruggere il giocatore difensore.
     */
    private void playerConquered() {
        this.players.remove(this.defender.getPlayer());
        /*
         * Manca da gestire il passaggio delle carte!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
         * E inoltre bisogna controllare se a qualche giocatore bisogna cambiare l'obbiettivo nel caso in cui
         * un giocatore diverso da quello corrente avesse come missione "Distruggi questo giocatore Difensore".
         */
    }

}