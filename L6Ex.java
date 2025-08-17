import java.util.Scanner;
public class L6Ex{
    public static void main(String[] args){
        System.out.println("**********Persentage calculator************");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks(Max 100) of Phy: ");
        int phy = sc.nextInt();
        System.out.print("Enter marks(max 100) of Che: ");
        int che = sc.nextInt();
        System.out.print("Enter marks(Max 100) of Math: ");
        float math=sc.nextInt();
        float p=phy+che+math;
        float pr=p/300;
        float pre=pr*100;
        System.out.println("The persentage is "+pre+" %");



    }
}