import java.util.Scanner;

public class test{
    static void add(int a,int b){
        int c = a+b;
        System.out.println(a+"+"+b+"="+c);
    }
    public static void main(String[] args){
        int x,y;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        x = sc.nextInt();
        System.out.println("Enter 2nd number: ");
        y=sc.nextInt();
        add(x,y);

    }
}