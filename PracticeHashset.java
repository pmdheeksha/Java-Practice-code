import java.util.HashSet;
public class PracticeHashset {

    // public static void main(String[] args) {
    //     HashSet<String> StudentID = new HashSet<>();
    //     StudentID.add("S001");
    //     StudentID.add("S002");
    //     StudentID.add("S003");
    //     StudentID.add("S004");
    //     StudentID.add("S002");
    //     System.out.println(StudentID);
    //     System.out.println(StudentID.size());
    //     System.out.println(StudentID.contains("S002"));
    //     for(String id:StudentID){
    //         System.out.println(id);
    //     }
    // }

    // UNIQUE CITY NAMES
    // public static void main(String[] args){
    //     HashSet<String> City = new HashSet<>();
    //     City.add("New York");
    //     City.add("Los Angeles");
    //     City.add("Phoenix");
    //     City.add("Chicago");
    //     City.add("Houston");
    //     City.add("Los Angeles");
    //     City.add("Phoenix");
    //     System.out.println(City);
    //     System.out.println(City.size());
    //     System.out.println(City.contains("Chicago"));
    //     System.out.println(City.remove("Houston"));
    //     System.out.println(City);
    //     for(String city:City){
    //         System.out.println(city);
    //     }
    // }

    //COMMON SUBJECTS
    public static void main(String[] args){
        HashSet<String> Subject1 = new HashSet<>();
        Subject1.add("Math");
        Subject1.add("Science");
        Subject1.add("English");
        Subject1.add("History");
        Subject1.add("Geography");
        System.out.println(Subject1);
        System.out.println(Subject1.size());
        System.out.println(Subject1.contains("Math"));
        System.out.println(Subject1.remove("History"));

        HashSet<String> Subject2 = new HashSet<>();
        Subject2.add("Math");
        Subject2.add("Science");
        Subject2.add("Art");
        Subject2.add("Music");
        Subject2.add("Physical Education");

        Subject1.retainAll(Subject2);
        System.out.println( Subject1);
        for(String subject:Subject1){
            System.out.println(subject);
        }
        Subject2.retainAll(Subject1);
        System.out.println( Subject2);
        for(String subject:Subject2){
            System.out.println(subject);
        }
    }


}
