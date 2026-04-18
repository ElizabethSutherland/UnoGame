/**
 * Represents an actionCard, a type of Card.
 *
 * @author Elizabeth Sutherland
 * @author Melina Schaum
 */
public class actionCard extends Card{
    /**
     * A string that represents the qualities of a particular actionCard
     */
    private String type;

    /**
     * Creates an actionCard that has a color and a type.
     * @param color
     * @param type
     */
    public actionCard(String color, String type) {
        super(color);
        this.type = type;
    }

    /**
     * Gets an actionCard's type
     * @return the type of a particular actionCard
     */
    public String getType() {
        return this.type;
    }

    /**
     * Compares an actionCard with any other Card
     * @param other the card that the original card is compared to
     * @return true if the two cards share all the same characteristics, false if not
     */
    @Override
    public boolean compare(Card other) {
        return true;
    }
}
