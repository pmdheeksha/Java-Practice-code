import java.util.*;
public class ArrayListpro{
    public static void main(String[] args) {
            ArrayList <String> fruits = new ArrayList<>();
            fruits.add("Apple");
            fruits.add("Banana");
            fruits.add("Mango");
            fruits.add("Orange");
            System.out.println(fruits); 
            System.out.println(fruits.size());
            fruits.remove("Mango");
            System.out.println(fruits);
            fruits.set(1, "Grapes");
            System.out.println(fruits);
            fruits.get(1);
            System.out.println(fruits);
            fruits.contains("Orange");
            System.out.println(fruits);
            for(String fruit:fruits){
                System.out.println(fruit);
            }
    }
}
        