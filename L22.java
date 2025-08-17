public class L22 {
    public static void main(String[] args){
        System.out.println("While loop");
        int a=0;
        while(a<5){
            System.out.println(a);
            a++;

        }
        System.out.println("Do while loop");
        int b=6;
        do{
            System.out.println(b);//This statement is excecute one time without chaking the condition
            b++;
        }while(b<5);
    }
}
