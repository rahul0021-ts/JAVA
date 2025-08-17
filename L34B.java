import java.util.Scanner;
//Fibonacci Series
public class L34B {
    static void fib(int n){
        int fib1=0;
        int fib2=1;
        int fib3=0;
        int temp=0;
        while(fib3<=n){
            System.out.print(fib3+" ");
            temp=fib3;
            fib1=fib2;
            fib2=temp;
            fib3=fib1+fib2;
        }


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number that up to whare you wanna print the Fibonacci series:>");
        int f=sc.nextInt();
        fib(f);


    }
}
