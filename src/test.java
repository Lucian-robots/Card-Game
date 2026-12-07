import java.util.ArrayList;

public class test {
    public static void main(String[]args) {

        // checking how the discard pile adds on to arrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Hello");
        list.add("Hey");
        list.add("What's up");
        // for discard pile, I need to pull the LAST INDEX, not the top because new objects get added to the bottom of the ArrayList

        System.out.println("l1: " + list.get(0) + " . ArrayList list: " + list);
    }
}
