import java.util.ArrayList;

/**
 * A class that represents a single player.
 *
 * @author Elizabeth Sutherland
 * @author Melina Schaum
 */
public class Player {
    /**
     * a String representing a player's name.
     */
    private String name;
    /**
     * An ArrayList of cards that represents the cards in a player's hand.
     */
    private ArrayList<Card> cards = new ArrayList<>();
    // each player has an arraylist of cards

    /**
     * Creates a player with a name.
     * @param name the given name.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Adds a card to the player's hand.
     * @param c the Card to be added.
     */
    public void add(Card c) {
        cards.add(c);
    }

    /**
     * Gets a player's name.
     * @return the name of the player.
     */
    public String getName() {
        return this.name;
    }


    /**
     * Gets the player's hand.
     * @return the player's hand.
     */
    public ArrayList<Card> getHand() {
        return cards;
    }

    /**
     * Checks if the player has just 1 card left in their hand.
     * @return whether true if there is exactly 1 card remaining, false if not
     */
    public boolean hasOneCard() {
        if (cards.size() == 1) {
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Checks if the player has just 0 card left in their hand.
     * @return whether true if they have no cards left, false if not
     */
    public boolean hasNoCards() {
        if (cards.size() == 0) {
            return true;
        }
        else {
            return false;
        }
    }

}
