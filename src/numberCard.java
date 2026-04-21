/**
 * A class that represents a numberCard, a type of Card.
 *
 * @author Elizabeth Sutherland
 * @author Melina Schaum
 */
public class numberCard extends Card{
    /**
     * An integer representing the number on the card.

     */
    private int num;

    /**
     * Creates a numberCard that has a color and a number.
     * @param color the given color
     * @param num the given number
     */
    public numberCard(String color, int num) {
        super(color);
        this.num = num;
    }

    /**
     * Gets a card's number
     * @return the number on the card.
     */
    public int getNum() {
        return this.num;
    }

    /**
     * Compares a numberCard with any other Card
     * @param other the card that the original card is compared to
     * @return true if the two cards share the same number or color, false if not
     */
    @Override
    public boolean compare(Card other) {
        if (this.getColor().equals(other.getColor())){
            return true;
        }
        if(other instanceof numberCard){
            if(this.num == ((numberCard) other).num){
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
        String property = getColor() + " " + getNum();
        return property;
    }

}
