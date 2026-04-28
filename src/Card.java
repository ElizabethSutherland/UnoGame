/**
 * A class that represents a card.
 *
 * @author Elizabeth Sutherland
 * @author Melina Schaum
 */
public abstract class Card {
    /**
     * Represents the color of a card
     */
    private String color;


    /**
     * Creates a card with a specific color
     * @param color the given color
     */
    public Card(String color) {
        this.color = color;
    }

    /**
     * Gets the card's color
     * @return the color of the card
     */
    public String getColor() {
        return this.color;
    }

    /**
     * Sets a Card's color
     * @param color the color that the card will be set to.
     */
    public void setColor(String color) throws Exception {
        if (!(color.equals("Red") || color.equals("Yellow") || color.equals("Green") || color.equals("Blue"))) {
            throw new Exception();
        }
        else {
            this.color = color;
        }

    }

    /**
     * Compares a card with another card
     * @param other the card that the original card is compared to
     * @return true if the two cards share all the same characteristics, false if not
     */
    public abstract boolean compare(Card other);

    /**
     * Gets the card's properties
     * @return String of the card's properties
     */
    public abstract String getProperties();
}
