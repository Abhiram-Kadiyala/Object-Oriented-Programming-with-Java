package Lab_Program_02;

class Employee{
    int id;
    String name;
    double salary;
    Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("ID:"+id);
        System.out.println("Name:"+name);
        System.out.println("Salary:"+salary);
        System.out.println("----------------");
    }
}
public class Lab_Program02{
    public static void main(String[] args){
        Employee obj1=new Employee(358,"Shivansh",10000);
        Employee obj2=new Employee(311,"Abhiram",160000);
        Employee obj3=new Employee(330,"Sufi",12000);
        Employee obj4=new Employee(319,"Kani",10000);
        obj1.display();
        obj2.display();
        obj3.display();
        obj4.display();
    }
}
