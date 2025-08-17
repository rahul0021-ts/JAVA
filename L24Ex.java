import java.util.Scanner;
public class L24Ex {
    public static void main(String[] args){
        Scanner S =new Scanner(System.in);
        int K=0;
        do {
            System.out.print("Enter the number:->");
            int m = S.nextInt();
            System.out.print("Enter the power:->");
            int n = S.nextInt();
            int D = 1;
            for (int i = 0; i < n; i++) {
                D = D * m;
            }
            System.out.println("The answer is " + D);
            System.out.println("You want to retry?(Yes=1||No=0)");
            K=S.nextInt();
        }while(K==1);
    }
}
