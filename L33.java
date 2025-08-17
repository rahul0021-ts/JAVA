public class L33 {
    //Variable Argument
    /*
    static int sum(int a,int b){
        return a+b;
    }
    static int sum(int a,int b,int c){
        return a+b+c;
    }
    static int sum(int a,int b,int c,int d){
        return a+b+c+d;
    }*/
    static int sum(int ...arr){
       // Available as  int [] arr; we can use this as Array....
        int result = 0;
        for(int a:arr){
            result +=a;
        }
        return result;
    }
    //In this you can pass minimum 1 argument and max any number of argument.
    /*static int sum(int x,int ...arr){
        int result = 0;
        for(int a:arr){
            result +=a;
        }
        return result;
    }*/
    public static void main(String[] args) {
        System.out.println("Hi Rahul");
        System.out.println("The sum of Nothing is "+sum());
        System.out.println("The sum of Nothing is "+sum(1));
        System.out.println("The sum of 4 and 5 is "+sum(4,5));
        System.out.println("The sum of 4 , 3 and 5 is "+sum(4,3,5));
        System.out.println("The sum of 2, 4 , 3 and 5 is "+sum(2,4,3,5));
        System.out.println("The sum of 1, 2, 4 , 3 and 5 is "+sum(1,2,4,3,5));
    }
}
