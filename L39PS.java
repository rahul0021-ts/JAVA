import java.util.Scanner;

class Employee{
    int sal;
    String name;
    public int getsal(){
        return sal;
    }
    public String getname(){
        return name;
    }
    public void setname(String n){
        name = n;

    }
}
class Cphone{
    public void  ring(){
        System.out.println("Ringing............");
    }
    public void Vibrat(){
        System.out.println("Vibrating..........");
    }
    public void callfriend(){
        System.out.println("Calling Pratik........");
    }
}
class Squre{
    int l;
    public void getlenth(int n){
        l=n;
    }
    public int areal(){
        return l*l;
    }
    public int perimeter(){
        return l*4;
    }
}
class Rectangle{
    int a;
    int b;
    public void getLB(int x,int y){
        a=x;
        b=y;
    }
    public int areal(){
        return a*b;
    }
    public int perimeter(){
        return (a+b)*2;
    }
}
class Circle{
    int t;
    double p= 3.14;
    public void getR(int v){
        t=v;
    }
    public void areac(){
        System.out.println("The Area of circle is "+ p*t*t);
    }
    public void PraC(){
        System.out.println("The Parameter of circle is "+ 2*p*t);
    }
}
public class L39PS {
    public static void main(String[] args) {
        /*
        //Problem 1) Create a class employee with following properties and method.
        Employee Rahul = new Employee();
        Rahul.setname("Rahul");
        Rahul.sal = 350000;
        System.out.println(Rahul.getname());
        System.out.println(Rahul.getsal());

        //Problem 2) Creating a class celphone with methods to print "Ringing" , "Vibrating" ,etc.
        Cphone M30s = new Cphone();
        M30s.callfriend();
        M30s.ring();
        M30s.Vibrat();*/

        //Problem 3) Creating a class squre with a method to initializ its side ,calculaying area ,parameter etc.
        Scanner sc = new Scanner(System.in);
        /*System.out.print("Enter the length of square:>");
        int x = sc.nextInt();
        Squre L1 = new Squre();
        L1.getlenth(x);
        System.out.println("The Area is "+L1.areal());
        System.out.println("The Parameter is "+L1.perimeter());
        */
        //Problem 4) create a class Rectangle and repeat problem 3.

        /*Rectangle R1 = new Rectangle();
        System.out.println("Enter length and brith:>");
        int m = sc.nextInt();
        int n = sc.nextInt();
        R1.getLB(m,n);
        System.out.println("The Area is "+R1.areal());
        System.out.println("The Parameter is "+R1.perimeter());
        */
        //Problem 5) Create 4 for the Circle...
        Circle C1 = new Circle();
        System.out.print("Enter the redius:>");
        int r = sc.nextInt();
        C1.getR(r);
        C1.areac();
        C1.PraC();








    }
}
