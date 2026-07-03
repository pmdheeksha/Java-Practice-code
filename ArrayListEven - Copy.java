import java.util.ArrayList;
public class ArrayListEven{
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(35);
        numbers.add(40);
        numbers.add(24);
        numbers.add(46);
        numbers.add(101);
        numbers.add(208); 
        for(int num:numbers){
            if(num%2==0){
                System.out.println(num);
            }

        }

    }
}
