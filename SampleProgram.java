import java.util.Scanner;
import java.util.HashSet;
public class SampleProgram{
public static boolean check(int[] arr){

    HashSet<Integer> set = new HashSet<>();
    for(int num:arr){
        if(set.contains(num)){
            return true;
        }
        set.add(num);
    }
    return false;
}
// public static void main(String[] args){
//     int[] arr = {1,2,3,4,5,6,7,8,9,10};
//     boolean hasDuplicates = check(arr);
//     for(int num:arr){
//         System.out.print(num+" ");
//     }
//     System.out.println(hasDuplicates);
// }

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
    }
    boolean hasDuplicates = check(arr);
    for(int num:arr){
        System.out.print(num+" ");
    }
    System.out.println(hasDuplicates);

}
}
