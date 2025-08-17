import java.util.Scanner;//Here we importing a scanner class which help to take the input from the user
public class L5{
    public static void main(String[] args){
        System.out.println("Taking input");
        Scanner sc = new Scanner(System.in);//creating the object of class Scanner (we can take any name for 'sc' as it is object)
        System.out.println("Enter number 1: ");
        int a=sc.nextInt();//using the object
        System.out.println("Enter number 2: ");
        int b=sc.nextInt();//Take the int input
        int sum=a+b;
        System.out.println("The sum of number is " +sum);

        //System.out.println("The sum of number is ");
        //System.out.println(sum);

        //********For cheking the data type***********
        /*boolean b1=sc.hasNextInt();
        System.out.println(b1);*/

        //**********Entering String****************
        String str1 = sc.next();//for single word
        System.out.println(str1);
        String str2 = sc.nextLine();//for hole line
        System.out.println(str2);
        /*
        Note for taking Char as input use
        --> char k = sc.next().charAt(0);
         */



    }

}