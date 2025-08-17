import java.util.Scanner;
public class L15PS{
    public static void main(String[] args){
        //Que 1 convert string to lower case
        String N = "Jack Parker";
        String N1 = N.toLowerCase();
        System.out.println(N1);

        //Que 2 replace spaces with underscore
        String text = "To Lower Case";
        text = text.replace(" ","_");//here we update the exsesting string
        System.out.println(text);//gives To_Lower_Case

        //Que 3
        String letter ="Dear <|name|>, Thanks a lot!";
        letter = letter.replace("<|name|>","Rahul");//this stape also called assisng string
        System.out.println(letter);

        //Que 4
        String mystr = "This string contains  double and   triple spaces";
        System.out.println(mystr.indexOf("  "));//double space
        System.out.println(mystr.indexOf("   "));//triple spaces

        //Que 5 escape sequence charecter....
        String myltter = "Dear Rahul,\n\tThis Java Course is Nice.\nThanks!";
        System.out.println(myltter);










    }
}