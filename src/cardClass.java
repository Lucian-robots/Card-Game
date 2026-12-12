public class cardClass {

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
            return "goldAmount: " + goldAmount;
        }
        else if (buildingHealth > 0) {
            return "buildingHealth: " + buildingHealth;
        }
        else if (actionValue > 0) {
            return "cardType: " + cardType + " . actionAmount: " + actionValue;
        }
        else {
            return "cardType: " + cardType;
        }
    }

}
