public class CollegeStudent {
    String name;
    int rollNumber;
    static String collegeName = "ABC College";  

    CollegeStudent(String sname, int srollNumber) {
        name =sname;
        rollNumber =srollNumber;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("College Name: " + collegeName);
        
    }

    public static void main(String[] args) {
        CollegeStudent c = new CollegeStudent("Dheeksha", 22009);
        CollegeStudent c1 = new CollegeStudent("Mithula", 22010);
        CollegeStudent c2 = new CollegeStudent("Brindha", 22011);

        c.display();
        c1.display();
        c2.display();
    }
}
