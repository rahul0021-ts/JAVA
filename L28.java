public class L28 {
    public static void main(String[] args){
        int [] marks;//A 1-D Array
        int [][] flats;//A 2-D Array
        flats = new int[2][3];
        flats[0][0]=101;
        flats[0][1]=102;
        flats[0][2]=103;
        flats[1][0]=201;
        flats[1][1]=202;
        flats[1][2]=203;

        System.out.println("Displaying 2-D array");
        for (int i=0;i< flats.length;i++){
            for (int j=0;j<flats[i].length;j++){
                System.out.print(flats[i][j] + " ");
            }
            System.out.println();
        }
    }
}
//Example of multiplication of two matrix
/*
import java.util.Scanner;
public class test{
    static Scanner sc =new Scanner(System.in);
    static void inp(int[][] X){
        for(int i=0;i<X.length;i++){
            for(int j = 0;j<X.length;j++){
                System.out.print("Enter the value for "+i+","+j+" :>");
                X[i][j] = sc.nextInt();
            }
        }
        System.out.println();
    }
    static void opu(int[][] X){
        for(int i=0;i<X.length;i++){
            for(int j = 0;j<X.length;j++){
                System.out.print(X[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    static void mul(int[][] X,int[][] Y){
        int[][] C = new int[3][3];
        for(int i=0;i<X.length;i++) {
            for (int j = 0; j < X.length; j++) {
                int t = 0;
                for(int k = 0;k<C.length;k++) {
                    t = t + X[i][k] * Y[k][i];
                }
                C[i][j] = t;
            }
        }
        opu(C);
    }

    public static void main(String[] args){
//        Scanner sc =new Scanner(System.in);
        int[][] A = new int[3][3];
        int[][] B = new int[3][3];
        //int[][] C = new int[3][3];
        //System.out.println(A.length);
        inp(A);
        inp(B);
        opu(A);
        opu(B);
        mul(A,B);


    }
}
 */