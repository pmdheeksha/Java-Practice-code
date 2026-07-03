import java.util.HashMap;
public class PracticeHashmap {

    //  STUDENT RECORD SYSTEM
    // public static void main(String[] args) {
    //     HashMap<String,Double> Record  = new HashMap<>();
    //     Record.put("Amit", 90.5);
    //     Record.put("Rohit", 85.0);  
    //     Record.put("Sakshi", 92.0);
    //     Record.put("Priya", 88.5);
    //     System.out.println(Record);
    //     System.out.println(Record.size());
    //     System.out.println(Record.get("Sakshi"));
    //     System.out.println(Record.remove("Priya"));
    //     System.out.println(Record.containsKey("Rohit"));
    //     for(String name:Record.keySet()){
    //         System.out.println(name);
    //     }
    // }

    // EMPLOYEE SALARY MANAGEMENT
    // public static void main(String[] args) {
    //     HashMap<String,Double> Salary  = new HashMap<>();
    //     Salary.put("Amit", 50000.0);
    //     Salary.put("Rohit", 60000.0);  
    //     Salary.put("Sakshi", 55000.0);
    //     Salary.put("Priya", 70000.0);
    //     System.out.println(Salary);
    //     System.out.println(Salary.size());
    //     System.out.println(Salary.get("Sakshi"));
    //     System.out.println(Salary.remove("Priya"));
    //     System.out.println(Salary.containsKey("Rohit"));
    //     for(String name:Salary.keySet()){
    //         System.out.println(name);
    //     }
    // }

    //PRODUCT INVENTORY
    public static void main(String[] args) {
        HashMap<String,Integer> Inventory  = new HashMap<>();
        Inventory.put("Laptop", 10);
        Inventory.put("Mobile", 20);  
        Inventory.put("Tablet", 15);
        Inventory.put("Headphones", 25);
        System.out.println(Inventory);
        System.out.println(Inventory.size());
        System.out.println(Inventory.get("Tablet"));
        System.out.println(Inventory.remove("Headphones"));
        System.out.println(Inventory.containsKey("Mobile"));
        for(String product:Inventory.keySet()){
            System.out.println(product);
        }
    } 
}

