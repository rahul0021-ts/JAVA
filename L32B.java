public class L32B {
    //*************Method Overloding****************
    static void foo(){
        System.out.println("Good Morning Sir!");
    }
    static void foo(int a){
        System.out.println("Good morning "+ a+ " Broo!!");
    }
    static void foo(int a,int b){
        System.out.println("Good morning "+ a + " Broo!!");
        System.out.println("Good morning "+ b + " Broo!!");
    }

    //Thats not gonna work by changing the return type.
    /*static int foo(int a){
        System.out.println("Good morning "+ a+ " Broo!!");
        return a;
    }*/
    public static void main(String[] args){
        foo();
        foo(3000);
        foo(2000,4000);
        //Arguments are actual values
        //parameters are like a and b

    }
}
