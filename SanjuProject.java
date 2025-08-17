import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SanjuProject {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        List<MyData> al=new ArrayList<MyData>();
        while(true){
            MyData m=new MyData();
            System.out.println("Enter Your Name:");

            String name=sc.next();
            m.setName(name);
            System.out.println("Enter Your Score:");

            int score=sc.nextInt();
            m.setScore(score);
            System.out.println("Quite y/n");
            String cond=sc.next();

al.add(m);
            if(cond.equals("y")){
                break;
            }


        }
        Collections.sort(al);
        System.out.println(al);
    }

}
