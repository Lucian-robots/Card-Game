public class cardClass {

    String cardType;

    public cardClass(String tempType){
        this.cardType = tempType;
    }

    
    @Override
    public String toString() {
        return "cardType: " + cardType;
    }
}
