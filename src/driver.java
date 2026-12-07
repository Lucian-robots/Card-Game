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
    20 action cards
        5 extra turn
        5 draw 2 cards


    */
    public static void makeDeck() {
        // make 30 gold cards0
        for (int i = 0; i < 30; i++) {
            cardClass c1 = new cardClass("Gold");
        }

        // make buildings
        for (int i = 0; i < 5; i++) {

        }
        
    }
    public static void main(String[] args) {
        //
        System.out.println(BLUE+"Welcome to unnamed card game!\nYou play by 1. Drawing a card, 2. Playing a card (or buying one) and 3. Discarding a card (Only if you have more than 7 cards) "+ANSI_RESET);
    }
}
