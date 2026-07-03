public class StudentDetails {
    String name;
    int age;
    double cgpa;
    StudentDetails(String Sname,int Sage,double Scgpa){
        name=Sname;
        age=Sage;
        cgpa=Scgpa;
    }
    void display(){
        System.out.println("Name"+name);
        System.out.println("Age"+age);
        System.out.println("CGPA"+cgpa);
    }
    public static void main(String[] args){
        StudentDetails s = new StudentDetails("Dheeksha",20,9.27);
        s.display();

    }
    
}
