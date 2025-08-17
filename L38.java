//OPPS

class Employee1{
    int id;
    String name;
    int salary;
    public void PrintDetails(){
        System.out.println("My ID is "+ id);
        System.out.println("My name is "+ name);
    }
    public int getSalary(){
        return salary;
    }
}
public class L38 {
    //DRY - DO not repeat yourself
    //Class - A class is the blueprint for creating object.
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Employee1 Rahul = new Employee1();//instantiating a new Employee Object
        Employee1 Pratik = new Employee1();//instantiating a new Employee Object
        //Setting Attributes
        Rahul.id = 12;
        Pratik.id = 4;
        Rahul.name = "Rahul";
        Pratik.name = "Pratik";
        Rahul.salary = 340000;
        Pratik.salary = 450000;

        //printing Attributes
        //System.out.println(Rahul.id);
        //System.out.println(Rahul.name);

        Pratik.PrintDetails();
        int sal = Pratik.salary;
        System.out.println(sal);

    }
}
