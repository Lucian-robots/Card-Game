public class cardClass {

    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";



    String cardType;
    int goldAmount;
    int buildingHealth;
    int actionValue;
    String blank;

    public cardClass(String tempType){
        this.cardType = tempType;
    }
    public cardClass(String tempType, int tempGold) {
        cardType = tempType;
        goldAmount = tempGold;
    }
    public cardClass(String tempType, int tempBuildingHealth, String tempBlank) {
        cardType = tempType;
        buildingHealth = tempBuildingHealth;
        blank = tempBlank;
    }
    public cardClass(String tempType, int tempActionValue, int turns) {
        cardType = tempType;
        actionValue = tempActionValue;
    }
    
    // getter methods
    public int getGold() {
        return goldAmount;
    }
    public String getCardType() {
        return cardType;
    }
    public int getBuildingH() {
        return buildingHealth;
    }
    public int getActionValue() {
        return actionValue;
    }
    public int getBlank() {
        int num = Integer.parseInt(blank);
        return num;
    }

    public void print(String string) {
        System.out.println(string);
    }
    // toString needs to be specific for different cards
    @Override
    public String toString() {
        if (goldAmount > 0) {
            return YELLOW + cardType + " " + goldAmount + ANSI_RESET;
        }
        else if (buildingHealth > 0) {
            return GREEN + cardType+ ", health is: " + buildingHealth + ANSI_RESET;
        }
        else if (actionValue > 0) {
            return RED + cardType + " " + actionValue + ANSI_RESET;
        }
        else {
            return "cardType: " + cardType;
        }
    }

}
