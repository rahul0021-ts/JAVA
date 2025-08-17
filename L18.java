import java.util.Scanner;
public class L18{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your age: ");
        int a = sc.nextInt();

        switch(a){
            case 18:
                System.out.println("You are 18");
                break;//Use to get out from the switch case........
            case 23:
                System.out.println("You are 23");
                break;
            case 68:
                System.out.println("You are 68");
                break;
            case 90:
                System.out.println("You are 90");
                break;
            default://If all cases not match then this will excecute!!!
                System.out.println("Enjoy your life!!!!");
        }
/*    Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        String n = sc.next();
        char n= sc.next().charAt(0);
        switch (n){
            case "Rahul":
                System.out.println("Hi Rahul");
                break;
            case 'A':
                System.out.println("Hi Rahul");
                break;
            default:
                System.out.println("Not in my Scope.....");
        }
*/
        /*if(a>56){
            System.out.println("You are not experienced");
        }
        else if(a>46){
            System.out.println("You are not semi-experienced");
        }
        else if(a>36){
            System.out.println("You are not semi-semi-experienced");
        }
        else{
            System.out.println("You are not experienced");
        }*/




    }
}
