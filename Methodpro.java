import java.util.Scanner;
public class Methodpro{
    // static void greet(){
    //     System.out.println("Hello,I am greet Method");
    // }
    // public static void main(String[] args){
    //     System.out.println("Before calling ");
    //     greet();
    //     System.out.println("After calling");
    // }



    // public static String great(){
    //     String greet = "Hello,I am greet Method";
    //     return greet;
    // }
    // public static void main(String[] args){
    //     System.out.println("Before calling ");
    //     System.out.println(great());
    //     System.out.println("After calling");
    // }

    static void greet(String name){
        System.out.println("Hello,"+name);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        greet(name);
    }
}
