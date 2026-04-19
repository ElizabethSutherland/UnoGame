import java.util.Random;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * A class that represents a Game of Uno.
 *
 * @author Elizabeth Sutherland
 * @author Melina Schaum
 */
public class Game {
    /**
     * An ArrayList of Players that represents the Game's players.
     */
    private ArrayList<Player> players = new ArrayList<>();
    /**
     * A Stack of Cards that represents the draw pile.
     */
    private Stack<Card> drawPile = new Stack<>();
    /**
     * A Stack of Cards that represents the discard pile.
     */
    private ArrayList<Card> discardPile = new ArrayList<>();

    /**
     * Creates a new Game, initializing players through scanner input and creating card stacks/distributing cards to players
     * through the distributeCards() method
     */
    public Game() {
        Scanner in = new Scanner(System.in);
        boolean valid = false;
        int num = 0;
        while(!valid) {
            System.out.println("How many players?: ");
            num = in.nextInt();

            if (num < 2 || num > 6) {
                System.out.println("Invalid number of players. Please enter a new number of players.");
            }
            else {
                valid = true;
            }
        }

        for (int i = 0; i < num; i++) {
            System.out.println("Enter player " + (i + 1) + "'s name: ");
            String name = in.next();
            Player newPlayer = new Player(name);
            players.add(newPlayer);
        }
        distributeCards();
    }

    /**
     * Creates a standard deck of Uno cards, distributes 7 of them to each player, and adds
     * the remaining ones to the draw pile. (used in Game constructor)
     */
    public void distributeCards() {
        createCardDeck();
        for (int i = 0; i < players.size(); i++) {
            for (int j = 0; j < 7; i++) {
                Card c = drawPile.pop();
                players.get(i).add(c);
            }
        }
    }

    public void createCardDeck() {
        ArrayList<Card> initialDeck = new ArrayList<>();

        // Creates all Red cards
        String color = "Red";
        numberCard c = new numberCard(color, 0);
        initialDeck.add(c);

        for (int i = 1; i < 10; i++) {
            c = new numberCard(color, i);
            initialDeck.add(c);
            c = new numberCard(color, i);
            initialDeck.add(c);

        }

        actionCard c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c);


        // Creates all Green Cards
        color = "Green";
        c = new numberCard(color, 0);
        initialDeck.add(c);

        for (int i = 1; i < 10; i++) {
            c = new numberCard(color, i);
            initialDeck.add(c);
            c = new numberCard(color, i);
            initialDeck.add(c);

        }

        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c);

        // Creates all yellow cards
        color = "Yellow";
        c = new numberCard(color, 0);
        initialDeck.add(c);

        for (int i = 1; i < 10; i++) {
            c = new numberCard(color, i);
            initialDeck.add(c);
            c = new numberCard(color, i);
            initialDeck.add(c);

        }

        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c);


        // Creates all Blue cards
        color = "Blue";
        c = new numberCard(color, 0);
        initialDeck.add(c);

        for (int i = 1; i < 10; i++) {
            c = new numberCard(color, i);
            initialDeck.add(c);
            c = new numberCard(color, i);
            initialDeck.add(c);

        }

        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c);

        shuffle(initialDeck);
    }

    /**
     * Completes a single turn of play for a player.
     * @param i the index in the players array that corresponds to the specific player.
     */
    public void play(int i) {

        // Determine if top card in discard pile is action card and do appropriate actions


        Player p = players.get(i);
        ArrayList<Card> validCards = new ArrayList<>();
        for (int n = 0; n < p.getHand().size(); n++) {
            Card c = p.getHand().get(n);
            if(c.compare(discardPile.get(discardPile.size() - 1))) {
                validCards.add(c);
            }
        }
        System.out.println("You can play: ");
        for (int n = 0; n < validCards.size(); n++) {
            Card c = validCards.get(n);
            System.out.println("("+n+") a " + c.getProperties());
        }
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        Card c = validCards.get(num);
        discardPile.add(c);
        p.getHand().remove(c);

        if (in.hasNext()) {
            if ((in.next().equals("uno") || in.next().equals("Uno")) && p.hasOneCard()) {
                System.out.println("Yay!!");
            } else {
                for (int n = 0; n < 4; n++) {
                    drawPileEmpty();
                    p.add(drawPile.pop());
                }
            }
        }
    }

    /**
     * Checks whether the draw pile is empty.
     * @return true if it is empty, false if not.
     */
    public void drawPileEmpty() {
        if (drawPile.empty()) {
            shuffle(discardPile);
        }
    }


    /**
     * Shuffles the discard pile once the draw pile is empty and randomly redistributes all the cards back to the drawPile stack.
     * @param deck the discard pile that needs to be shuffled.
     */
    public void shuffle(ArrayList<Card> deck) {
        Random rnd = new Random();
        Stack<Card> shuffledDeck = new Stack<>();
        int size = deck.size();
        for (int i = 0; i < size; i++ ){ //Runs for each card in the given deck.
            int index = rnd.nextInt(0, deck.size()); //Picks a random card from the deck and adds it to a new stack.
            shuffledDeck.push(deck.get(index));
            deck.remove(index); //Removes random card from original deck, so that it isn't picked again.
        }
        discardPile = deck;
        drawPile = shuffledDeck; //Updates the drawPile to be the newly shuffled stack.
    }

    /**
     * Plays an entire game of uno.
     */
    public void playGame() {
        return;
    }



    // Supplementary notes that may be helpful:
    // On each player's turn:
    // method that (using help from the "compare" methods in card class) traverses through cards in players hand and checks
    // which ones can be played on the top card in the discard pile (lists options using getName methods in card classes and tells user to pick
    // appropriate index in their array of cards (if not, call a method that allows user to draw a card from the draw pile)
    // this card is then placed on top of the discard stack. (if card is +4 or a wild, then player will be prompted to change its color)

    // If the top card is an action card:
    // beforehand...if card on top of discard is an action card, then take the appropriate action.
    // skip: update i in the arraylist so that it refers to the next player (boolean saying it was acknowledged)
    // draw 2: player must automatically draw two cards from the draw pile...cards should be added to their arraylist of cards
    // draw 4: the player who plays this card will be prompted to change the color of the card....the player who receives it will
    // have to draw 4 cards from the draw pile...they will be added to their card arraylist
    // reverse: switches the state of the "clockwise" boolean, impacting the way i changes and in what order the players
    // are accessed in the arraylist


    // Supposed to use stacks here: (undo-redo?)
    // will need a method for drawing card from draw pile
    // will need a method for discarding card in discard pile


    // big method that runs the entire game (using methods above + some others from card class)

    // if draw pile (stack) is empty, then cards in draw pile need to be shuffled somehow and added to the draw pile
}
