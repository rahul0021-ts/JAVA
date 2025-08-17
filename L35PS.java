import java.util.Scanner;

public class L35PS {
    static void tab(int x){
        for(int i=1;i<=10;i++){
            System.out.println(i*x);
            //System.out.format("%d X %d = %d\n",x,i,x*i);
        }

    }
    static void pat(int y){
        for (int i=0;i<y;i++){
            for(int j=0;j<i;j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    static int nat(int n){
        if(n==1){//Base condition of recursive function
            return 1;
        }
        else {
            return n + nat(n-1);//To print the n natural number
        }
    }
    static void pat2(int y){
        for (int i=y;i>0;i--){
            for(int j=0;j<i;j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    static int fib(int n){
        if(n==1){
            return 0;
        } else if (n==2) {
            return 1;
        }else {
            return fib(n-1) + fib(n-2);
        }
    }

    static int avg(int ...arr){
        int S=0;
        for(int a:arr){
            S=S+a;
        }
        return S;
    }
    public static void main(String[] args) {
        //problem 1)Write a java method to print multiplication table of a number n;
        Scanner sc =new Scanner(System.in);
        //System.out.print("Enter the number to print its table:>");
        //int n = sc.nextInt();
        //tab(n);

        //Problem 2)Write a program using function to print the following pattern;
        //*
        //* *
        //* * *
        //* * * *
        //System.out.print("Enter the pattern size:>");
        //int m=sc.nextInt();
        //pat(m);

        //Problem 3)Write a recursive function to calculate sum of first n natural numbers;
        //System.out.print("Enter how manay natural number you want to sum:>");
        //int u=sc.nextInt();
        //int c=nat(u);
        //System.out.println(c);

        //Problem 4) Write a function to print the following pattern;
        //System.out.print("Enter the pattern size:>");
        //int g=sc.nextInt();
        //pat2(g);

        //Problem 5) Write a function to print nth term of fibonacci series using recursion;
        //Fibonacci series->0 1 1 2 3 5 8 13 21 34 55 89
        //System.out.println("Enter the nth number:>");
        //int e=sc.nextInt();
        //int r=fib(e);
        //System.out.println("The nth term is "+r);
        //Problem 6)Write a function to find average of a set of numbers passed as argument;
        int w = avg(2,3,5);
        System.out.println("The sum is "+w);


    }
}
