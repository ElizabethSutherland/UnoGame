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
     * @param color the color of the action Card being created
     * @param type the type of the action card being created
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
        if (this.type.equals("Wild") || this.type.equals("WildDrawFour")) {
            return true;
        }
        if (this.getColor().equals(other.getColor())){
            return true;
        }
        if(other instanceof actionCard){
            if(this.type.equals(((actionCard) other).type)){
                return true;
            }
        }
        return false;
    }

    /**
     * Gets card's properties
     * @return the card's properties
     */
    @Override
    public String getProperties() {
        String property = getColor() + " " + getType();
        return property;
    }
}
