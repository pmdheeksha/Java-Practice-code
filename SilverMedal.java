import java.util.Scanner;
public class SilverMedal{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        int largest = arr[0];

        for(int i = 1; i < n; i++) {
        if(arr[i] > largest) {
        largest = arr[i];
    }
}
        int secondLarg = arr[0];

        for(int i = 0; i < n; i++) {
        if(arr[i] != largest && arr[i] > secondLarg) {
        secondLarg = arr[i];
    }
}
    System.out.println(secondLarg);
}
}
        