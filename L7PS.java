import java.util.Scanner;
class L7PS {
    public static void main(String[] args) {
        //Que 1 add of 3 number
        int a=4;
        int b=5;
        int c=8;
        int sum=a+b+c;
        System.out.println(sum);

        //Que 2 calculate CGPA
        float sub1=68;
        float sub2=89;
        float sub3=78;
        float cgpa = (sub1+sub2+sub3)/30;
        System.out.println("CGPA is "+ cgpa);

        //Que 3 taking user name print output with his name.
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter your name : ");
        String name=sc.next();
        System.out.println("Good Morning "+name+" Sir!!");

        //Que 4 Km to Miles convert
        System.out.print("Enter the value (in KM): ");
        float km=sc.nextInt();
        double con=0.621;
        double mil=con*km;
        System.out.println("The "+km+" Km is "+mil+" Miles.");

        //Que 5 cheaking number is int or not....
        System.out.print("Enter the number: ");
        System.out.println(sc.hasNext());




    }
}