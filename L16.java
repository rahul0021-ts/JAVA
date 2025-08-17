import java.util.Scanner;
public class L16{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age = sc.nextInt();
        if(age>18){
            System.out.println("Yes boy you can drive!");
        }
        else{
            System.out.println("No boy you can not drive yet!");
        }
        
        
        System.out.println("Enter the password sir!");
        int pass = 9011;
        int P = sc.nextInt();
        if(P==pass){
            System.out.println("Wellcome sir !!");
        }
        else{
            System.out.println("Wrong password!!");

        }
        
        int age2 = 18;
        boolean cond = (age2==18);
        if(cond){//if condition is true then this will excecute...........
            System.out.println("Yes boy you can drive!");
        }
        else{
            System.out.println("No boy you can not drive yet!");
        }












    }
}