import java.util.ArrayList;
public class PracticeArrayList{

    // STUDENT NAMES MANAGEMENT   

    // public static void main(String[] args){
    //     ArrayList<String> Names=new ArrayList<>();
    //     Names.add("Dheeksha");
    //     Names.add("Mithula");
    //     Names.add("Deepa");
    //     Names.add("Rasika");
    //     Names.add("Nithya");
    //     System.out.println(Names);
    //     System.out.println(Names.size());
    //     System.out.println(Names.set(1,"Dharani"));
    //     System.out.println(Names.get(3));
    //     System.out.println(Names.contains("Dheeksha"));
    //     System.out.println(Names.remove(2));
    //     for(String name:Names){
    //         System.out.println(name);
    //     }
    
//  INTEGER LIST OPERATION

//     public static void main(String[] args){
//     ArrayList<Integer> numbers = new ArrayList<>();
//     numbers.add(1000);    
//     numbers.add(2000);
//     numbers.add(3000);
//     numbers.add(4000);
//     numbers.add(5000);
//     System.out.println(numbers);
//     System.out.println(numbers.size());
//     System.out.println(numbers.remove(2));
//     System.out.println(numbers.set(1,2500));
//     System.out.println(numbers.get(1));
//     System.out.println(numbers.contains(3000)); 
//     for(int number:numbers){    
//         System.out.println(number);


//      }
// }


// PRODUCTS LIST MANAGEMENT
public static void main(String[] args){
    ArrayList<String> products = new ArrayList<>();
    products.add("Laptop");
    products.add("Mobile");
    products.add("Tablet");
    products.add("Headphones");
    System.out.println(products);
    System.out.println(products.size());
    System.out.println(products.remove(2));
    System.out.println(products.set(1,"Smartwatch"));
    System.out.println(products.get(1));
    System.out.println(products.contains("Tablet")); 
    for(String product:products){    
        System.out.println(product);
    } 
  }
}
