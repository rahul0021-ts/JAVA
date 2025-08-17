import java.util.Scanner;
public class L25PS {
    public static void main(String[] args){
        /*1)Write a program to print the following pattren
            * * * *
            * * *
            * *
            *
          */
        /*int n=5;
        for(int i=n;i!=-1;i--){
            for(int j=0;j<i;j++){
                System.out.print("* ");
            }
            System.out.print("\n");
        }*/
        //write program to sum first n even numbers using while loop
        /*int sum=0;
        int n=10;
        for(int i=1;i<=n;i++){
            if(i%2==0){
                sum=sum+i;
            }
        }
        System.out.println("The sum is "+ sum);*/
        //3)write a program to print multiplication table of a given number n;
        Scanner sc = new Scanner(System.in);
        /*System.out.print("Enter which table you want to make:>");
        int l=sc.nextInt();
        for (int i=1;i<=10;i++){
            System.out.println(i*l);

        }
        //4)Write a program to print multiplication table of 10 in reverse order.
        System.out.print("enter the number to make table in reverse order:>");
        int k=sc.nextInt();
        for (int i=k;i>0;i--){
            System.out.println(i*k);
        }*/
        //5)write a program to find factorial of a given number using for loop.
        /*System.out.print("Enter the number to find the factorial:>");
        int f=sc.nextInt();
        int j=1;
        for(int i=1;i<=f;i++){
            j=j*i;

        }
        System.out.println("The factorial of "+f+" is "+j+".");

        //6)repeat (5) using while loop
        int m=1;
        int n=1;
        while(m!=f){
            m++;
            n=n*m;


        }
        System.out.println("The factorial of "+f+" is "+n+" using while loop.");*/
        //9)write a program to calculate the sum of the number accuring in the multiplication table of 8
        System.out.print("Enter the table number you want to sum:>");
        int r= sc.nextInt();
        int sum = 0;
        for(int i=1;i<=10;i++){
            System.out.print((i*r) + " ");
            sum=sum+(i*r);

        }
        System.out.println();
        System.out.println("The sum of all the character is "+sum);


    }
}
