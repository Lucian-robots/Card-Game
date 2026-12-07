import java.util.ArrayList;
//

public class driver {
    
    // terminal color things
    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";

    public static ArrayList<cardClass> deck = new ArrayList<>();
    public static ArrayList<cardClass> shuffledDek = new ArrayList<>();
    public static int health;
    public static int playerMoves;
    public static int comMoves;


    // make the deck
    // makeDeck needs to make gold, certain cards like buildings and allat
    /*
    80 cards total
    30 gold cards
        all have values of 2
    20 buildings
        10 halls
        5 massive halls
        5 mansions
    18 action cards
        6, extra turn
        6, draw 2 cards
        6, Skip next turns

    */
    
    public static void makeDeck() {
        // make 30 gold cards0
        for (int i = 0; i < 30; i++) {
            cardClass c1 = new cardClass("Gold");
            deck.add(c1);
        }

        // make buildings
        for (int i = 0; i < 10; i++) {
            cardClass c2 = new cardClass("Hall", 10, " ");
            deck.add(c2);
        }
        for (int i = 0; i < 5; i++) {
            cardClass c3 = new cardClass("Massive Hall", 15, " ");
            deck.add(c3);
        }
        for (int i = 0; i < 5; i++) {
            cardClass c4 = new cardClass("Mansion", 20, " ");
            deck.add(c4);
        }

        // action cards
        for (int i = 0; i < 20; i++) {
            cardClass d1 = new cardClass("Extra Turn", 2);
            cardClass d2 = new cardClass("Draw Card", 2);
            cardClass d3 = new cardClass("Skip next Turn", 0);
            deck.add(d1);
            deck.add(d2);
            deck.add(d3);
        }
        
    }
    public static void main(String[] args) {
        //
        System.out.println(BLUE+"Welcome to unnamed card game!\nYou play by 1. Drawing a card, 2. Playing a card (or buying one) and 3. Discarding a card (Only if you have more than 7 cards) "+ANSI_RESET);
    }
}
