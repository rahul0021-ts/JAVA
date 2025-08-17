import java.util.Scanner;
public class L29PS {
    public static void main(String[] args){
        //1) Create a array of 5 floats and calculate their sum
        /*float[] MK ={23.5f,45.6f,87.6f,55.6f,98.5f};
        float sum=0;
        for (int i=0;i<MK.length;i++){
            sum=sum+MK[i];
        }
        System.out.println("The sum is "+ sum);*/

        //2) write a program to find out whether a given integer is present in an array or not.
        Scanner S = new Scanner(System.in);
        /*System.out.print("Enter the number you want to find out:>");
        int n = S.nextInt();
        int[] M = {2,4,6,8,10,12,14,16,18,20};
        int flag=0;
        for (int i=0;i<M.length;i++){
            if(M[i]==n){
                flag=1;
            }
        }
        if(flag==1){
            System.out.println(n + " is present in the Array.");
        }
        else{
            System.out.println(n + " is NOT present in the Array.");
        }

        //3)Calculate the average marks from an array contaning marks of all students in physics using for-each loop
        int SM = 0;
        int L=M.length;
        for (int element:M){
            SM=SM+element;
        }
        int Avg=SM/L;
        System.out.println("The AVG is "+Avg);*/

        //4)create a java program to add two matrix of 2*3.
        /*int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int[][] C = new int[2][3];

        for (int i=0;i<A.length;i++){
            for (int j=0;j<A[i].length;j++){
                System.out.print("Enter value in block" + "["+i+"]"+"["+j+"] OF A Matrix :>");
                A[i][j]=S.nextInt();
            }
        }
        for (int i=0;i<B.length;i++){
            for (int j=0;j<B[i].length;j++){
                System.out.print("Enter value in block" + "["+i+"]"+"["+j+"] OF B Matrix :>");
                B[i][j]=S.nextInt();
            }
        }
        System.out.println("*********MATRIX A************");
        for (int i=0;i<A.length;i++){
            for (int j=0;j<A[i].length;j++){
                System.out.print(A[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("*********MATRIX B************");
        for (int i=0;i<B.length;i++){
            for (int j=0;j<B[i].length;j++){
                System.out.print(B[i][j]+" ");
            }
            System.out.println();
        }
        for (int i=0;i<A.length;i++){
            for (int j=0;j<A[i].length;j++){
                C[i][j]=A[i][j]+B[i][j];
            }
        }
        System.out.println("***************THE SUM OF A & B IS*************** ");
        for (int i=0;i<C.length;i++){
            for (int j=0;j<C[i].length;j++){
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }*/

        //5)Write a java program to reverse a Array.
        /*int[] N = {2,4,6,8,10,12,14,16,18,20};
        //int a = Math.floorDiv(5,2);//5/2=2.5=>2. it gives nearest integer.
        //System.out.println(a);
        System.out.println("Before Reverse");
        for (int element:N){
            System.out.print(element+" ");
        }
        System.out.println();
        int l = N.length;
        int n = Math.floorDiv(l,2);//divide array in to the half
        int temp;
        for (int i=0;i<n;i++){
            //swap N[i] and N[l-1-i]
            temp=N[i];
            N[i]=N[l-1-i];
            N[l-1-i]=temp;
        }
        System.out.println("After Reverse");
        for (int element:N){
            System.out.print(element+" ");
        }*/

        //6) Write a java program to find the max element in an array.
        int[] G={2,5,80,4,90,9,13};
        int max=-1;
        int m=G.length;
        for (int i=0;i<m;i++){
            if(G[i]>max){
                max = G[i];
            }
        }
        System.out.println("Max number in Array is "+max);

        //7) write a program to find the min number from the array
        int[] D={2,5,80,4,90,1,13};
        int min=1000;
        int p=G.length;
        for (int i=0;i<p;i++){
            if(D[i]<min){
                min = D[i];
            }
        }
        System.out.println("Min number in Array is "+min);

        //8) write a program to find whether an array is sorted or not
        int[] U={2,4,6,8,9,12,35,67,5};
        int e =U.length;
        int flag=0;
        for (int i=0;i<=e-1;i++){
            if(U[i]>U[i+1]){
                flag=1;
                break;
            }
            else{
                flag=0;
            }

        }
        if(flag==1){
            System.out.println("The array is NOT sorted");
        }
        else{
            System.out.println("The array is sorted");
        }


    }
}
