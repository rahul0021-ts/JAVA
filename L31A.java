import java.util.Scanner;
public class L31A {
    static int logic(int x,int y){//Creating the method
        //here x and y are the copys of original data you defind or enter
        int z;
        if(x>y){
            z=x+y;
        }
        else{
            z=(x+y)*5;
        }
        return z;//returing the value thet we calculated
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Methods in java
        int a=5;
        int b=7;
        int c;

        c=logic(a,b);//calling the method directly becouse of static
        //logic(5,7)-->60
        //c=60;
        /*if(a>b){
            c=a+b;
        }
        else{
            c=(a+b)*5;
        }
        int a1=2;
        int b1=1;
        int c1;
        if(a1>b1){
            c1=a1+b1;
        }
        else{
            c1=(a1+b1)*5;
        }*/
        System.out.println(c);
        //System.out.println(c1);
    }
}
