public class cardClass {

    String cardType;
    int goldAmount;
    int buildingHealth;
    

    public cardClass(String tempType){
        this.cardType = tempType;
    }
    public cardClass(String tempType, int tempGold) {
        goldAmount = tempGold;
    }
    public cardClass(String tempType, int tempBuildingHealth, String blank) {
        buildingHealth = tempBuildingHealth;
    }
 
    
    @Override
    public String toString() {
        if (goldAmount > 0) {
            return "goldAmount: " + goldAmount;
        }
        else if (buildingHealth > 0) {
            return "buildingHealth: " + buildingHealth;
        }
        else {
            return "cardType: " + cardType;
        }
    }

}
