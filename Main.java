// The Collection Framework in defined in the java.util package
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        // Creating an Object of ArrayList
        ArrayList<String> Animals = new ArrayList<>();
        // Add Elements to ArrayList
        Animals.add("Lion");
        Animals.add("Tiger");
        Animals.add("Cheetah");
        System.out.println("============= Printing Current Array==========");
        System.out.println(Animals);
        Animals.clear();
        System.out.println("============= Printing Cleared Array==========");
        System.out.println("Empty ArrayList: " + Animals);
        if(Animals.isEmpty()){
            System.out.println("ArrayList is empty");
        } else {
            System.out.println("ArrayList is not empty");
        }
        Animals.add("Lion");
        Animals.add("Tiger");
        Animals.add("Cheetah");
        System.out.println("The Size of Array: " + Animals.size());
        System.out.println("Adding more Elements to ArrayList " + Animals.add("Dog"));
        System.out.println(Animals);
        Animals.remove("2"); // Removes the String at Index 2
        System.out.println(Animals);
    }
}