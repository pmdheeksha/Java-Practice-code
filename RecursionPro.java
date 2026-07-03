public class RecursionPro{
    // static int factorial(int n){
    //     if(n==0){
    //         return 1;
    //     }
    //     else{
    //         return n*factorial(n-1);
    //     }
    // }
    // public static void main(String[] args){
    //     int n = 5;
    //     int result = factorial(n);
    //     System.out.println(result);
    // }

    

    // static void printNumbers(int n) {
    // if (n == 0) {
    //     return;
    // }
    // System.out.println(n);
    // printNumbers(n - 1);
    // }
    // public static void main(String[] args) {
    //     printNumbers(5);

    // }

    static void printNumbers(int n) {
        if (n == 0) {
            return;
        }
        printNumbers(n - 1);
        System.out.println(n);
    }
}