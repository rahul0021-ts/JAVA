import java.util.Scanner;
public class L17{
    public static void main(String[] args){

         boolean a=true;
         boolean b=true;//If any one condition is false then result is false.
         boolean c=true;
         if(a && b && c){//It evoluvet left to right
             System.out.println("Y");
         }
        else{
             System.out.println("N");
         }

/*
Note :&&-->Logical AND
      ||-->Logical OR
      ! -->Logical NOT
 */
        boolean x=true;
        boolean y=false;//If both the condition are false then it gives false other wise true
        if(x || y){//It evoluvet left to right
            System.out.println("Y");
        }
        else{
            System.out.println("N");
        }

        boolean A = true;
        boolean B = false;

        System.out.print("Not(A) is ");
        System.out.println(!A);
        
        System.out.print("Not(B) is ");
        System.out.println(!B);






    }
}