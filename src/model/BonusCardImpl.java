package model;
/**
 * 
 * Class implementing the concept of BonusCard.
 *
 */
public class BonusCardImpl implements BonusCard {

    private final Bonus type;

    /**
     * 
     * @param type
     *          type of bonus of this card.
     *
     */
    public BonusCardImpl(final Bonus type) {
        super();
        this.type = type;
    }

    @Override
    public Bonus getBonusType() {

        return this.type;
    }

}
