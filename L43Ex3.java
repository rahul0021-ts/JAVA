import java.util.Scanner;
import java.util.Random;

class Games{
    public int number;
    public int inputnumber;
    public int noOfGuesses = 0;

    public int getNoOfGuesses() {
        return noOfGuesses;
    }

    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }

    Games(){
        Random rand = new Random();
        this.number = rand.nextInt(100);
    }

    void takeUserInput(){
        System.out.println("Guess the number");
        Scanner sc = new Scanner(System.in);
         inputnumber = sc.nextInt();
    }
    boolean isCorractNumber() {
        noOfGuesses++;
        if (inputnumber == number){
            System.out.format("You Guessed it Right , it was %d\n You gussed it in %d attempts " ,number,noOfGuesses);
            return true;
        } else if (inputnumber<number) {
            System.out.println("Too less....");
        }else if (inputnumber>number) {
            System.out.println("Too high....");
        }
        return false;


    }

}
public class L43Ex3 {
    public static void main(String[] args) {
        /*
        Crate a class Game which allows a user to play "Guess the Number "
        games once . Game shoud have the folowing methods.
        1. Constructor to generate the random number
        2. takeUserInput to take a user input number
        3. isCorrectNumber() to detect whether the number entered by the user is true
        4. getter and setter for noOfGuesses
        use properties such as noOf Guesses(int) , etc to get this to done task done!
         */
        Games g = new Games();
        boolean b = false;
        while (!b) {
            g.takeUserInput();
            b = g.isCorractNumber();
            System.out.println(b);

        }
    }
}
