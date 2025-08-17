import java.util.Scanner;

class Game{
    //String[][] T = new String[3][3];
    int[][] M = {{1,2,3},{4,5,6},{7,8,9}};
    public static int counter = 0;
    public void show(){
        for (int i=0;i<3;i++){
            System.out.print("|  ");
            for (int j=0;j<3;j++){
                System.out.print(M[i][j] + "  |  ");
            }
            System.out.println();
            System.out.println("----------------------");
        }
    }
    public void CH(int C,int S){
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                if(C==M[i][j]){
                    M[i][j]=S;
                }

            }
        }
        counter++;

    }

    public int CHK(){
        for (int i=0;i<3;i++){
                if (M[i][0]==M[i][1] && M[i][1]==M[i][2]){
                    return 1;
                } else if (M[0][i]==M[1][i] && M[1][i]==M[2][i]) {
                    return 1;
                } else if (M[0][0]==M[1][1] && M[1][1]==M[2][2]) {
                    return 1;
                } else if (M[0][2]==M[1][1] && M[1][1]==M[2][0]) {
                    return 1;
                }

        }
        return 0;
    }
}
public class OX {
    public static void main(String[] args) {
        Game T1 = new Game();
        //T1.ex();
        Scanner sc = new Scanner(System.in);
        int flag = 0;
        T1.show();
        //T1.CH(4,69);
        //T1.show();
        int O;
        int X;
        while (flag == 0){
            System.out.print("PLAYER 1]Enter the number where you want to place O=69::>");
            O = sc.nextInt();
            T1.CH(O,69);
            T1.show();
            flag = T1.CHK();
            if (flag==1){
                System.out.println("**********PLAYER 1 IS WINNER!!!!!!**********");
                break;
            } else if (T1.counter>=9) {
                System.out.println("**********Game is Drrow*******************");
                System.out.println("NO one is Winner........");
                System.out.println("Restart the Game........");
                break;

            }

            System.out.print("PLAYER 2]Enter the number where you want to place X=11::>");
            X = sc.nextInt();
            T1.CH(X,11);
            T1.show();
            flag = T1.CHK();
            if (flag==1){
                System.out.println("**********PLAYER 2 IS WINNER!!!!!!**********");
                break;
            }else if (T1.counter>=9) {
                System.out.println("**********Game is Drrow*******************");
                System.out.println("No one is winner..........");
                System.out.println("Restart the Game..........");
                break;

            }

        }
        System.out.println("**************************THE FINAL RESULT******************************");
        T1.show();



    }
}
