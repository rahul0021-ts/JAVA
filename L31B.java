import java.util.Scanner;
public class L31B {
    //Here we call the method by another way by removing the static key word
    //now we need to create a object to use this method
    //whenever we create a static method we we can use it in static class only [main()] without creating an object
    int logic(int x,int y){//Creating the method without static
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
        L31B obj = new L31B();//here we create a object of class L31B

        c=obj.logic(a,b);//calling the method by using object

        System.out.println(c);

    }
}