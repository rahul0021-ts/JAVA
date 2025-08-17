import java.util.Scanner;

public class L34A {
    //fact(n) = n*n-1*n-2*n-3.......*1
    //fact(5) = 5*4*3*2*1=>120
    //fact(n) = n*fact(n-1)
    //fact(0) = 1
    //fact(1) = 1
    static int fact(int n){
        if(n==0 || n==1){
            return 1;
        }
        else {
            return n * fact(n-1);
        }


    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the number to find the factorial:> ");
        int x = sc.nextInt();
        System.out.println("The Factorial is "+fact(x));

    }
}
