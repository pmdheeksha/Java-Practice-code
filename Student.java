class Student {
    // int id;
    // String name;

    // Default Constructor
    // Student() {
    //     id = 101;
    //     name = "Dheeksha";
    // }

    // void display() {
    //     System.out.println(id);
    //     System.out.println(name);
    // }

    // public static void main(String[] args) {
    //     Student s = new Student();
    //     s.display();


 

    // int id;
    // String name;

    //  Parameterized Constructor
    // Student(int studentId, String studentName) {
    //     id = studentId;
    //     name = studentName;
    // }

    // void display() {
    //     System.out.println(id + " " + name);
    // }

    // public static void main(String[] args) {

    //     Student s1 = new Student(101, "Dheeksha");
    //     Student s2 = new Student(102, "Rahul");
    //     Student s3 = new Student(103, "Priya");

    //     s1.display();
    //     s2.display();
    //     s3.display();
    // }

    // copy constructor
    // int id;
    // String name;

    // Student(Student s) {
    //     id = s.id;
    //     name = s.name;
    // }
    // Student(int studentId, String studentName) {
    //     id = studentId;
    //     name = studentName;
    // }
    // void display() {
    //     System.out.println(id + " " + name);
    // }

    // public static void main(String[] args){
        
    //     Student s1 = new Student(101, "Dheeksha");
    //     Student s2 = new Student(s1);
    //     s1.display();
    //     s2.display();
    // }

    // constructor overloading

    Student(){
        System.out.println("Default");
    }
    Student(String name,int age){
        System.out.println(name+" "+age);
    }
    public static void main(String[] args) {
       new Student();
       new Student("Alice");
       new Student("Alice",22);
      
    }
}
