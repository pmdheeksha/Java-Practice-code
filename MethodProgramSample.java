import java.util.Scanner;
public class MethodProgramSample{
// GREATEST NUMBER IN AN ARRAY
//     public static int largest(int[] arr){
//         int largest = arr[0];
//         for(int i=1;i<arr.length;i++){
//             if(arr[i] > largest){
//                 largest = arr[i];
//             }
//         }
//         return largest;
//     }
//    public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int largest = largest(arr); 
//         System.out.println(largest);


        
//     }

// SMALLEST NUMBER IN AN ARRAY
// public static int smallest(int[] arr){
//     int smallest = arr[0];
//     for(int i=1;i<arr.length;i++){
//         if(smallest>arr[i]){
//             smallest = arr[i];
//         }
//     }
//     return smallest;
// }
// public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     int[] arr =new int[n];
//     for(int i=0;i<n;i++){
//         arr[i] = sc.nextInt();
//     }
//     int smallest=smallest(arr);
//     System.out.println(smallest);
// }

public static int even(int[] arr){
    int evenCount = 0;
    for(int i=0;i<arr.length;i++){
        if(arr[i]%2==0){
            evenCount++;
        }
    }
    return evenCount;
      

}

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }

    
}
}





