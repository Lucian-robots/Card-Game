import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class driver {
    
    // terminal color things
    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";

    public static ArrayList<cardClass> deck = new ArrayList<>();
    public static ArrayList<cardClass> shuffledDeck = new ArrayList<>();
    public static ArrayList<cardClass> playerHand = new ArrayList<>();
    public static ArrayList<cardClass> comHand = new ArrayList<>();
    public static ArrayList<cardClass> discardPile = new ArrayList<>();
    public static ArrayList<cardClass> shop = new ArrayList<>();

    public static int health;
    public static int playerMoves;
    public static int comMoves;
    public static int playerDraw;
    public static int computerDraw;
    public static int playerTurns;
    public static boolean playerSkipped;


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
    
    public static ArrayList<cardClass> makeDeck() {
        // make 30 gold cards
        // 9, gold 5
        // 11, gold 10
        // 5, gold 15
        // 5, gold 20
        for (int i = 0; i < 9; i++) {
            cardClass c1 = new cardClass("Gold", 5);
            deck.add(c1);
        }
        for (int i = 0; i < 11; i++) {
            cardClass c2 = new cardClass("Gold", 10);
            deck.add(c2);
        }
        for (int i = 0; i < 5; i++) {
            cardClass c19 = new cardClass("Gold", 15);
            deck.add(c19);
        }
        for (int i = 0; i < 5; i++) {
            cardClass c45 = new cardClass("Gold", 20);
            deck.add(c45);
        }

        // make buildings
        for (int i = 0; i < 10; i++) {
            cardClass c2 = new cardClass("Base Building", 5, " ");
            deck.add(c2);
        }
        for (int i = 0; i < 5; i++) {
            cardClass c3 = new cardClass("Outpost", 10, " ");
            deck.add(c3);
        }
        for (int i = 0; i < 5; i++) {
            cardClass c4 = new cardClass("Army Base", 20, " ");
            deck.add(c4);
        }

        // action cards
        for (int i = 0; i < 20; i++) {
            cardClass d1 = new cardClass("Extra Turn", 2, 0);
            cardClass d2 = new cardClass("Draw Card", 2, 0);
            cardClass d3 = new cardClass("Skip next Turn", 1, 0);
            deck.add(d1);
            deck.add(d2);
            deck.add(d3);
        }
        return deck;
    }

    public static void drawCards() {
        playerHand.add(deck.remove(0));
    }
    public static void comDraw() {
        comHand.add(deck.remove(0));
    }
    
    public static void shuffleCards() {
        // make the deck, then make the shuffled deck
        shuffledDeck = makeDeck();
        Collections.shuffle(shuffledDeck); 
    }

    public static int indexCards(String card) {
        int num = 0;
        for (int i = 0; i < playerHand.size(); i++) {
            if (playerHand.get(i).getCardType().equals(card)) {
                num++;
            }
        }
        return num;
    }
    
    // prob changing this
    public static void discard(int index) {
        discardPile.add(playerHand.remove(index));
    }

    public static void startGame() {   
        // makeDeck();
        shuffleCards();
        for (int i = 0; i < 7; i++) {
            drawCards();
            comDraw();
        }
    }

    public static ArrayList<cardClass> threeCardsShop = new ArrayList<>();
    public static void generateShop() {
        threeCardsShop.clear();
        for (int i = 0; i < 12; i++) {
            cardClass c1 = new cardClass("Armory", 25, "30");
            shop.add(c1);
        }
        for (int i = 0; i < 7; i++) {
            cardClass c2 = new cardClass("Plane Hanger", 30, "50");
            shop.add(c2);
        }
        for (int i = 0; i < 4; i++) {
            cardClass c3 = new cardClass("Pentagon", 37, "65");
            shop.add(c3);
        }
        Collections.shuffle(shop);
        for (int i = 0; i < 3; i++) {
            threeCardsShop.add(shop.remove(i));
            // add the 3 cards to the shop
        }
        // make the 3 card shop for the methods later
    }

    public static void getAdvice() {
        System.out.println("Your hand is " + playerHand);
        int buildings = 0;
        int baseScore = 0;
        int baseBuildingCount = 0;
        int fiveGoldC = 0;
        for (int i = 0; i < playerHand.size(); i++) {
            if (playerHand.get(i).getCardType().equals("Outpost") || playerHand.get(i).getCardType().equals("Army Base") || playerHand.get(i).getCardType().equals("Base Building")) {
                buildings++;
            }
            if (playerHand.get(i).getCardType().equals("Outpost")) {
                baseScore += 15;
            }
            else if (playerHand.get(i).getCardType().equals("Army Base")) {
                baseScore += 20;
            }
            else if (playerHand.get(i).getCardType().equals("Base Building")) {
                baseScore += 10;
                baseBuildingCount++; 
            }
            else {
                System.out.println(".");
            } 
            if (playerHand.get(i).getGold() == 5) {
                fiveGoldC++;
            }
        }
        if (buildings < 3) {
            System.out.println("You need to get more buildings!");
        }
        else if (baseBuildingCount >= 3 || baseScore < 30) {
            System.out.println("You have too many Base Buildings so focus on buildings with higher score values!");
        }
        if (fiveGoldC > 2) {
            System.out.println("You need to discard your low gold cards like the 5 gold ones ");
        }

    }

    public static void shop() {
        generateShop();
        Scanner scanner = new Scanner(System.in);
        int choice = 1000000;
        while (choice != 5) {
            System.out.println("Welcome to the shop! Do you want to 1. View your hand, 2. Look at things to buy, 3. Get advice on what to buy, 4. Buy something, 5. Exit shop");
            choice = scanner.nextInt();
            if (choice == 1) {
                System.out.println("Your hand: " + playerHand);
            }
            else if (choice == 2) {
                //generateShop();
                System.out.println(threeCardsShop);
            }
            else if (choice == 3) {
                getAdvice();
            }
            else if (choice == 4) {
                buyCard();
            }
            else if (choice == 5) {
                System.out.println("Exitting shop...");
            }
            else {
                System.out.println("Invalid Input");
            }
        }
    }

    public static void buyCard() {
        int cardPrice;
        int playerDebt = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("What card do you want to buy: " + threeCardsShop + " enter a value 1-3");
        int choice = scanner.nextInt();
        choice -=1;
        if (!(choice >= 0 || choice <= 2)) {
            System.out.println("Invalid Input");
            buyCard();
        }
        else {  
            cardClass cardToBuy = threeCardsShop.get(choice);
            cardPrice = cardToBuy.getBlank();
            
            if (getAllGold() < cardPrice) {
                System.out.println("You do not have enough money gng xd");
            }

            else {
                while (playerDebt < cardPrice) {
                    indexGold();
                    for (int i = 0; i < playerHand.size(); i++) {
                        System.out.println("What gold card will you use"); 
                    }
                    System.out.println(playerGold + " Pick the gold card you want to use to pay 1-" + playerGold.size());
                    int goldIndex = scanner.nextInt();
                    goldIndex-=1;
                    playerDebt+=playerGold.get(goldIndex).getGold();
                }
                System.out.println("You bought the card!");
                playerHand.add(threeCardsShop.remove(choice));
            }
        }
        System.out.println("Exitting shop..."); 
    }

    public static ArrayList<cardClass> playerGold = new ArrayList<>();
    public static void indexGold() {
        for (int i = 0; i < playerHand.size(); i++) {
            if (playerHand.get(i).getCardType().equals("Gold")) {
                playerGold.add(playerHand.get(i));
            }
        }
    }

    public static int getAllGold() {
        int total = 0;
        for (int i = 0; i < playerGold.size(); i++) {
            total += playerGold.get(i).getGold();
        }
        return total;
    }

    public static void playCard() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Your hand: " + playerHand);
        System.out.println(ANSI_UNDERLINE+"\nWhat card do you want to play? 1-" + playerHand.size() + ANSI_RESET + "\n" );
        int card = scanner.nextInt();
        card-=1;
        cardClass c1 = playerHand.get(card);
        if (c1.getCardType().equals("Draw 2")) {
            System.out.println("Player can draw 2");
            playerDraw+=2;
        }
        else if (c1.getCardType().equals("Extra Turn")) {
            playerTurns++;
        }
        else if (c1.getCardType().equals("Skip next player")) {
            playerSkipped = true;
        }
        else {
            System.out.println("ERROR");
        }

    }

    public static void gameDriver() {
        startGame();
        String input;
        Scanner scanner = new Scanner(System.in);
        int intInput;
        // should be when they stop playing
        while (playerHand.size() > 0) {
            System.out.println(YELLOW+"\nYou have " + playerHand.size() + " cards currently"+ANSI_RESET);
            System.out.println(RED+"Your hand: "+ ANSI_RESET+ playerHand);
            // System.out.println("\nDECK:"+shuffledDeck+"\n");
            System.out.println(ANSI_UNDERLINE+"1. Drawing a card, 2. Playing a card, 3. Buy cards, and 4. Discarding a card (Only if you have more than 7 cards"+ANSI_RESET);
            intInput = scanner.nextInt();
            if (intInput == 1) {
                System.out.println("Drawing a new card");
                drawCards(); 
            } 
            else if (intInput == 2) {
                // use play card 
                System.out.println("Playing card...");
                playCard();
            }
            else if (intInput == 3) {
                System.out.println("Welcome to the shop!");
                shop();
            }
            else if (intInput == 4) {
                System.out.println("What card do you want to get rid of? " + playerHand + "\n" + ANSI_UNDERLINE + "Enter a card 1-"+playerHand.size() + " to discard");
                int index = scanner.nextInt();
                index-=1;
                discard(index);
            }
            else {
                System.out.println("Invalid Input ");
            }
            
            if (playerHand.size() > 10) {
                System.out.println(BLUE+"Your hand is too big so you have to discard"+ANSI_RESET);
                System.out.println("What will you discard: " + playerHand + " Enter a card 1-" + playerHand.size() + " to discard");
                int discardIndex = scanner.nextInt();
                discardIndex -= 1;
                discard(discardIndex);
            }
            //
            if (playerTurns == 1) {
                System.out.println(RED+"You have an extra turn"+ANSI_RESET);
            }
            // computer turn here
            computerController();
        }
    }

    public static void discard(String type, String player) {
        if (player.equals("Player")) {

        }  
        else if (player.equals("Computer")) {
            
            if (type.equals("Action")) {
                discardPile.add(comHand.remove(indexCardsCom("Skip next Turn")));
            }
            else if (type.equals("Gold")) {
                discardPile.add(comHand.remove(indexCardsCom("Gold")));
            }
        }
        else { 
            System.out.println(RED+" DISCARD ERROR "+ANSI_RESET);
        }
    }

    public static cardClass bestCardShop;
    public static int getStatShop(int minHealth) {
        bestCardShop = null;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < shop.size(); i++) {
            if (shop.get(i).getBuildingH() > minHealth) {
                if (shop.get(i).getBuildingH() > max) {
                    max = shop.get(i).getBuildingH();
                    bestCardShop = shop.get(i);
                }
            }
        }
        return max;
    }

    // will return any stat about their hand like total gold, b-health, goofy card count 
    public static int getStat(String thing, String player) {
        ArrayList<cardClass> poop = new ArrayList<>();
        int totalh = 0;
        if (player.equals("Player")) {
            if (thing.equals("b-health")) { 
                
              for (int i = 0; i < playerHand.size(); i++) {
                    if (playerHand.get(i).getBuildingH() > 0) {
                        poop.add(playerHand.get(i));                        
                    }
                }
                for (int z = 0; z < poop.size(); z++) {
                    totalh += poop.get(z).getBuildingH();
                }
            }
            return totalh;
        }
        else {
            if (thing.equals("b-health")) {
                
              for (int i = 0; i < comHand.size(); i++) {
                    if (comHand.get(i).getBuildingH() > 0) {
                        poop.add(comHand.get(i));                        
                    }
                }
                for (int z = 0; z < poop.size(); z++) {
                    totalh += poop.get(z).getBuildingH();
                }
            }
        }
        return totalh;
    }

    public static void main(String[] args) {
        System.out.println(BLUE+"Welcome to unnamed card game!\n"+ANSI_RESET);
        System.out.println("Card class cheat code: " + YELLOW + " Yellow cards are Gold" + ANSI_RESET + " , " + GREEN + "Green cards are " + ANSI_UNDERLINE + "BUILDING" + ANSI_RESET + GREEN + " cards. " + ANSI_RESET + "and " + RED +" Red cards are ACTION cards" + ANSI_RESET);
        gameDriver();
    }

    public static int indexCardsCom(String card) {
        int index = 0;
        for (int i = 0; i < comHand.size(); i++) {
            if (comHand.get(i).getCardType().equals(card)) {
                index = i;
            }
        }
        return index;
    }

    // computer bot. I want to die
    public static void computerController() {
        System.out.println("Computer turn");
        if (searchCom("Gold") > 3) {
            System.out.println("Com is buying a card"); 
            // shop();
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                if (shop.get(i).getBuildingH() > 10) {
                    compBuyCard();
                }
            } 
        }
        else if (indexActionCards() >= 3) {
            System.out.println("Computer Discarding"); // discard the action card
            discard("Action", "Computer");
        }
        else if (comHand.size() > 10) {
            discard("Gold", "Computer"); 
        }
        else {
            drawCardCom();
        }
    }
    
    public static void drawCardCom() {
        comHand.add(shuffledDeck.remove(0));
    }

    public static int searchCom(String card) {
        int count = 0;
        for (int i = 0; i < comHand.size(); i++) {
            if (comHand.get(i).getCardType().equals(card)) {
                count++;
            }
        }
        return count;
        
    }

    public static ArrayList<cardClass> comGold = new ArrayList<>();
    public static int getComGold() {
        int total = 0;
        for (int i = 0; i < comHand.size(); i++) {
            if (comHand.get(i).getCardType().equals("Gold")) {
                comGold.add(comHand.get(i));
                total += comHand.get(i).getGold();
            } 
        }
        return total;
    }

    public static int indexActionCards() {
        int total = 0;
        for (int i = 0; i < comHand.size(); i++) {
            if (((((((((((((comHand.get(i).getActionValue() > 0))))))))))))) {
                total+=1;
            }
        }
        return total;
    }

    public static void compBuyCard() {
        int comDebt = 0;
        int index = 0;
        int cardPrice = bestCardShop.getBlank();
        if ((getComGold() > 25) && (getStatShop(20) > 25)) {
            shop.remove(bestCardShop);
            while(comDebt < cardPrice) {
                comDebt+=comGold.get(index).getGold();
                index++;
            }
            comHand.add(bestCardShop);
        }
        else {
            // don't buy anything if com doesn't have any money
        }
    }

    public static void endGame() {
        int playerTotal = 0;
        int comTotal = 0;
        for (int i = 0; i < playerHand.size(); i++) {
            playerTotal += playerHand.get(i).getBuildingH();
        } 
        for (int z = 0; z < comHand.size(); z++) {
            comTotal += comHand.get(z).getBuildingH();
        } 
    }

}
