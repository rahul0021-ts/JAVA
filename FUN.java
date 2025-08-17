import java.util.Scanner;
//Code for just fun...................
public class FUN {
    static void PN(int a){
        for (int i=1;i<=a;i++){
            for (int j=1;j<=i;j++) {
                System.out.print(j + "  ");
            }
            System.out.println();
        }
    }
    static void PNA(int a) {
        for (int i = 1; i <= a; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "  ");
            }
            System.out.println();
            if (i == a) {
                for (int k = a - 1; k >= 0; k--) {
                    for (int j = k; j > 0; j--) {
                        System.out.print((k+1)-j + "  ");
                    }
                    System.out.println();

                }
            }
        }
    }
    static void ST(int x) {
        for (int i=x;i>0;i--){
            for(int j=i;j>0;j--){
                System.out.print("   ");
            }
            for (int z=0;z<(x+1)-i;z++) {
                System.out.print(" *    ");
            }
            System.out.println();
        }
    }
    static void STD(int x) {
        for (int i=x;i>0;i--){
            for(int j=i;j>0;j--){
                System.out.print("   ");
            }
            for (int z=0;z<x-i;z++) {
                System.out.print(" *    ");
            }
            System.out.println();
            if(i==1){
                for (int k=0;k<x;k++) {
                    for (int j = 0; j < k; j++) {
                        System.out.print("   ");
                    }
                    for (int z = x; z > k; z--) {
                        System.out.print(" *    ");
                    }
                    System.out.println();
                }
            }

        }
    }
    static void PNAD(int a) {
        for (int i = 1; i <= a; i++) {
            for (int z=a-i;z>0;z--){
                System.out.print("    ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print((i+1)-j + "   ");
            }
            for (int j = 1; j <= i; j++) {
                if (j!=1) {
                    System.out.print(j + "   ");
                }
            }
            System.out.println();
            if (i == a) {
                for (int k = a - 1; k >= 0; k--) {
                    for (int z=0;z<a-k;z++){
                        System.out.print("    ");
                    }
                    for (int j = k; j > 0; j--) {
                        System.out.print((k+1)-((k+1)-j) + "   ");
                    }
                    for (int j = k; j > 0; j--) {
                        if(((k+1)-j)!=1) {
                            System.out.print((k + 1) - j + "   ");
                        }
                    }
                    System.out.println();

                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the how many rows you want to print:>");
        int n = sc.nextInt();
        //PN(n);
        //PNA(n);
        PNAD(n);
        //ST(n);
        //STD(n);

    }
}
