import java.util.Scanner;
public class L23 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        for(int i=1;i<=10;i++){
            System.out.println(i);
        }
        System.out.print("Enter the end number where you want to print the odd number:->");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i%2!=0) {
                System.out.println(i);
            }
        }
        //Also you can use
        //2n=Even numbers =0,2,4,6,8 where n=0 to n
        //(2n+1)=Odd numbers =1,3,5,7,9 where n=0 to n

        //Decrementing for loop
        System.out.println("Decrimenting for loop");
        for(int i=10;i!=0;i--){
            System.out.println(i);
        }
    }

}
