import java.util.Scanner;
public class L13{
    public static void main(String[] args){
        String name = new String("Rahul");
        System.out.println(name);
        //OR
        String name1 = "Rahul";
        System.out.println(name1);//Note Strings are imutable

        System.out.print("The name is ");
        System.out.println(name1);

        int a = 6;
        float b = 5.674f;
        System.out.printf("The value of a is %d and value of b is %f", a,b);//we can assign the values at the location as we want in the sequence
        System.out.println();
        //Note : for this we use printf or format to use this tecnique
        System.out.format("The value of a is %d and value of b is %f", a,b);
        System.out.println();
        /*
        Note : %d-->for int
        %f--> for float
        %c--> for char
        %s--> for String
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String st =  sc.next();//for one word..........
        System.out.println("The name is "+st);

        Scanner sm = new Scanner(System.in);

        System.out.println("Enter your full name:");
        String sn =  sm.nextLine();//for a line.........
        System.out.println("The full name is "+sn);







    }
}