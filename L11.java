import java.util.Scanner;
public class L11{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Marks of Math:");
        float a = sc.nextFloat();
        System.out.println("Enter the Marks of phy:");
        float b = sc.nextFloat();
        System.out.println("Enter the Marks of chm:");
        float c = sc.nextFloat();
        System.out.println("Enter the Marks of bio:");
        float d = sc.nextFloat();
        System.out.println("Enter the Marks of eng:");
        float e = sc.nextFloat();

        float sum = a+b+c+d+e;

        System.out.println("The sum of marks is "+ sum);
        float per = (sum/500)*100;
        System.out.println("The persentage is "+ per +" %");


    }
}