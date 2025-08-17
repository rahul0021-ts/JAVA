public class L24 {
    public static void main(String[] args){
        //break and continue using loop
        System.out.println("************BREAK*****************");
        for(int i=0;i<5;i++){
            System.out.print(i);
            System.out.println(" Java is great");
            if(i==2){
                System.out.println("Ending the loop");
                break;//This directly exit the loop
            }
        }
        System.out.println("****************CONTINUE*****************");

        for(int i=0;i<10;i++){
            System.out.print(i + ")");
            System.out.println(" Java is great");
            if(i==2){
                continue;
            }
            System.out.println("Rahul");//this will not print when i=2 becoause of continue statement
        }
    }
}
