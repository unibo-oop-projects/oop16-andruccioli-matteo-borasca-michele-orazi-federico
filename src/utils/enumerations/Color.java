package utils.enumerations;

/**
 * 
 * Enumeration that contains the possible colors of the players.
 *
 */
public enum Color {
    /**
     * List of the possible colors.
     */
    YELLOW("Yellow"), RED("Red"), GREEN("Green"), BLUE("Blue"), PURPLE("Purple"), BLACK("Black");

    private final String name;

    Color(final String name) {
        this.name = name;
    }

    /**
     * @return a string containing the color name.
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return this.name();
    }
}
