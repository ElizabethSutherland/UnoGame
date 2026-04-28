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
     * Boolean that represents whether any player is out of cards.
     */
    private boolean outOfCards = false;

    /**
     * String that represents the winner of the game.
     */
    private String winner;

    boolean used = false;
    boolean nextTurnDone;

    boolean positive = true;
    boolean skip = false;

    /**
     * Creates a new Game, initializing players through scanner input and creating card stacks/distributing cards to players
     * through the distributeCards() method
     */
    public Game() {
        Scanner in = new Scanner(System.in);
        boolean valid = false;
        int num = 0;

        // User indicates the number of players in teh game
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

        // User enters the player's names
        for (int i = 0; i < num; i++) {
            System.out.println("Enter player " + (i + 1) + "'s name: ");
            String name = in.next();
            Player newPlayer = new Player(name);
            players.add(newPlayer);
        }

        // Card deck is created and 7 cards are distributed to each player
        distributeCards();
    }

    /**
     * Creates a standard deck of Uno cards, distributes 7 of them to each player, and adds
     * the remaining ones to the draw pile. (used in Game constructor)
     */
    public void distributeCards() {
        createCardDeck();
        for (int i = 0; i < players.size(); i++) {
            for (int j = 0; j < 7; j++) {
                Card c = drawPile.pop();
                players.get(i).add(c);
            }
        }
        discardPile.add(drawPile.pop());
    }

    /**
     * Creates a standard deck of Uno cards.
     */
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
        initialDeck.add(c2);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c2);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c2);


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
        initialDeck.add(c2);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c2);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c2);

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
        initialDeck.add(c2);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c2);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c2);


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
        initialDeck.add(c2);
        c2 = new actionCard(color, "DrawTwo");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Skip");
        initialDeck.add(c2);


        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);
        c2 = new actionCard(color, "Reverse");
        initialDeck.add(c2);

        c2 = new actionCard(color, "Wild");
        initialDeck.add(c2);
        c2 = new actionCard(color, "WildDrawFour");
        initialDeck.add(c2);

        shuffle(initialDeck);
    }

    /**
     * Completes a single turn of play for a player.
     * @param i the index in the players array that corresponds to the specific player.
     */
    public void play(int i) {
        Player p = players.get(i);
        ArrayList<Card> validCards = new ArrayList<>();
        if (nextTurnDone == true) {
            used = false;
        }
        else {
            used = true;
        }

        // Makes player draw two or four cards if a DrawTwo or WildDrawFour is on top of the discardPile.
        if (used == false) {
            Card topCard = discardPile.get(discardPile.size()-1);
            if (topCard instanceof actionCard) {
                if (((actionCard) topCard).getType().equals("DrawTwo")) {
                    for (int j = 0; j < 2; j++) {
                        drawPileEmpty();
                        p.add(drawPile.pop());
                    }
                    System.out.println(p.getName() + ": A draw two card is on top. You have drawn two cards, so you now have " + p.getHand().size() + " cards in your hand.");
                    System.out.println();
                    used = true;
                    nextTurnDone = false;
                    return;
                }
                else if (((actionCard) topCard).getType().equals("WildDrawFour")) {
                    for (int j = 0; j < 4; j++) {
                        drawPileEmpty();
                        p.add(drawPile.pop());
                    }
                    System.out.println(p.getName() + ": A wild draw four card is on top. You have drawn four cards, so you now have " + p.getHand().size() + " cards in your hand.");
                    System.out.println();
                    used = true;
                    nextTurnDone = false;
                    return;
                }
            }
        }


        // If top card in the discard pile is not a DrawTwo or a WildDrawFour,
        // Find valid cards in the players hand and add to validCards arrayList.
        for (int n = 0; n < p.getHand().size(); n++) {
            Card c = p.getHand().get(n);
            if(c.compare(discardPile.get(discardPile.size() - 1))) {
                validCards.add(c);
            }
        }
        Card top = discardPile.get(discardPile.size() -1);

        // If player has at least one valid card
        if (!validCards.isEmpty()) {

            // Print out the values of cards that can be played
            System.out.println(p.getName() + ": Top card is a " + top.getProperties() +". You can play: ");
            for (int n = 0; n < validCards.size(); n++) {
                Card c = validCards.get(n);
                System.out.println("("+n+") a " + c.getProperties());
            }

            // Allow user to select which card they would like to play; exception caught if player doesn't enter a number.
            Scanner in = new Scanner(System.in);
            int check = 0;
            while(check != 1) {
                try {
                    int num = in.nextInt();
                    Card c = validCards.get(num);
                    check++;
                    // Add chosen card to discard pile and remove from player's hand.
                    discardPile.add(c);
                    p.getHand().remove(c);
                    if (c instanceof actionCard) {
                        // If the played card is a wildcard
                        if (((actionCard) c).getType().equals("Wild") || ((actionCard) c).getType().equals("WildDrawFour") ) {

                            // Allow user to see the cards in their hand and choose the new color for the wildcard.
                            Scanner color = new Scanner(System.in);
                            System.out.println("These are all the remaining cards in your hand:");
                            for (int n = 0; n < p.getHand().size(); n++) {
                                Card card = p.getHand().get(n);
                                System.out.print(card.getProperties() + ", ");
                            }
                            System.out.println();
                            System.out.println();
                            System.out.println("Enter your chosen color EXACTLY: Red, Yellow, Green, Blue.");


                            // Ensures that the player enters a valid color name.
                            boolean validColor = false;
                            while (validColor == false){
                                try {
                                    String newColor = color.next();
                                    c.setColor(newColor);
                                    validColor = true;
                                } catch(Exception e) {
                                    System.out.println("Invalid color. Please try again.");
                                }
                            }
                        }
                        else {
                            if (((actionCard) c).getType().equals("Reverse")) {
                                if (positive == true) {
                                    positive = false;
                                }
                                else {
                                    positive = true;
                                }
                            }
                            if (((actionCard) c).getType().equals("Skip")) {
                                skip = true;
                            }
                        }
                    }
                }catch (Exception e){
                    System.out.println("Not a valid card. Please enter one of the listed numbers.");
                    if (in.hasNext()){
                        in.next();
                    }
                }
            }

            System.out.println("You now have " + p.getHand().size() + " cards left in your hand.");
            System.out.println();

            // This is not working correctly -- make it just prompt-based?
            if (p.hasOneCard()) {
                System.out.println("Say Uno:");
                String word = in.next();

                if ((word.equals("uno") || word.equals("Uno"))) {
                    System.out.println("Yay! You said uno!");
                    System.out.println();
                    }
                else {
                    System.out.println("You did not say uno when you had one card remaining. Penalty: +4 cards.");
                    for (int n = 0; n < 4; n++) {
                        drawPileEmpty();
                        p.add(drawPile.pop());
                    }
                }
            }

            nextTurnDone = true;
        }

        // If the player has no valid cards...has to draw a card.
        else {
            drawPileEmpty();
            Card c = drawPile.pop();
            p.add(c);
            System.out.println(p.getName() + ": You have no valid cards. You now have " + p.getHand().size() + " cards in your hand.");
            System.out.println();
        }

        if (p.getHand().size() == 0) {
            outOfCards = true;
            winner = p.getName();
        }
    }





    /**
     * Checks whether the draw pile is empty and shuffles the discardPile if it is.
     */
    public void drawPileEmpty() {
        if (drawPile.empty()) {
            Card c = discardPile.remove(discardPile.size()-1);
            shuffle(discardPile);
            discardPile.add(c);
            System.out.println("Draw pile was out of cards. Shuffle successful");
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

    public int updatei(int i) {
        if (positive == true) {
            i++;
            if (skip == true) {
                i++;
            }
            skip = false;
            if (i > players.size() - 1) {
                i = i - players.size();
            }
        }
        else {
            i--;
            if (skip == true) {
                i--;
            }
            skip = false;
            if (i < 0) {
                i = i + players.size();
            }
        }
        return i;
    }


    /**
     * Plays an entire game of uno.
     */
    public void playGame() {
        int i = 0;
        while (true) {
            play(i);
            i = updatei(i);
            if (outOfCards == true) {
                break;
            }

        }
        System.out.println("The winner of the game is " + winner + ". Congratulations!!");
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
