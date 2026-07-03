public class Employee {
    int id;
    String name;
    int salary;
    Employee(int eid,String ename,int esalary){
        id=eid;
        name=ename;
        salary=esalary;

    }
    void display(){
        System.out.println(id);
        System.out.println(name);
        System.out.println(salary);
    }



    public static void main(String[] args){
        Employee e = new Employee(2321,"Mithula",50000);
        e.display();
    }
}
