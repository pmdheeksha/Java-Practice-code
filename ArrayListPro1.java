import java.util.ArrayList;
public class ArrayListPro1 {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);    
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        System.out.println(numbers);
        System.out.println(numbers.size());
        System.out.println(numbers.remove(2));
        System.out.println(numbers.set(1,25));
        System.out.println(numbers.get(1));
        System.out.println(numbers.contains(30));
        for(int number:numbers){    
            System.out.println(number);
        }
    }
}
