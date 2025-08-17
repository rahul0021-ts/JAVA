import java.util.Scanner;

class Lab{
    public String name;
    //public int Bnum;
    public int[] IDbooks = new int[20];
    public String[] Nambooks = new String[20];
    public String[] Abooks = new String[20];

    void addBook(int i ,int Bnum ,String k){
        Scanner sc = new Scanner(System.in);
            IDbooks[i] = Bnum;
            Nambooks[i] = k;
    }
    void prtABooks(){
        for(int i = 0;i<20;i++){
            System.out.println((i+1)+")"+IDbooks[i]+"  "+Nambooks[i]);
        }

    }

}
public class L51EX4 {
    public static void main(String[] args) {
        //You have to implement a library using java class library
        //Methods: addBook , issueBook , returnBook , ShowAvailableBooks
        //Properties : Array to store the available books , array to store the issued books
        Lab t1 = new Lab();
        Scanner s = new Scanner(System.in);
        int i=0;
        boolean h = true;
        while (h==true){
            int n;
            String st;
            int o;
            System.out.println("Enter the ID of book:>");
            n = s.nextInt();
            System.out.println("Enter the book name:>");
            st = s.next();
            t1.addBook(i,n,st);
            i++;
            System.out.println("You want to add another book ?");
            o =s.nextInt();
            if (o==1){
                h=true;
            }
            else if (o==0) {
                h=false;
            }
            else {
                System.out.println("invaled input");
                break;
            }

        }
        t1.prtABooks();


    }
}
