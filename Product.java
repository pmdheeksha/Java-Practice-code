import java.util.Scanner;
public class Product{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long product = 1;
        for(int i=0;i<=n;i++){
            product = product * sc.nextInt();
        }
        System.out.println(product);
    }
}
