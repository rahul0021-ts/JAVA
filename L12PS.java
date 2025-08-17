import java.util.Scanner;
public class L12PS{
    public static void main(String[] args){
         //Que 1
        float a = 7/4 * 9/2; // Ans is 4 becouse of int 7/4=1,9/2=4,1*4=4.0 but when we do like that.....
        System.out.println(a);
        float b = 7/4f * 9/2f;//Ans is 7.875 which is correct.........
        System.out.println(b);

        //Que 2--Program to encrypt a grade by adding 8 to it. decrypt it to show the coorect grade.
        char grade = 'B';
        grade = (char)(grade + 8);//encrypt also //type casting(force fully changing )
        System.out.println(grade);//Output is J

        grade = (char)(grade - 8);//decrypting
        System.out.println(grade);//Output is B

        //Que 3--> Use comparison operater to find out whther a given number is greater then the user enter number or not
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        System.out.println(a>8);

        //Que 4 write expration in java program....
        int v=6;
        int u=4;
        int s=2;
        System.out.println((v*v-u*u)/(2*a*s));

        //Que 5-->find the value of the following expration.
        int x = 7;
        int y = 7*49/7+35/7;
        System.out.println(y);






    }
}