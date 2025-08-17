import java.util.Scanner;
public class L19PS{
    public static void main(String[] args){
         //Que 1
        int a=10;
        if(a==11){
            System.out.println("I am 11");

        }
        else{
            System.out.println("I am not 11");
        }
        //Que 2 find out whether a student is pass or fail if it requrires total 40%
        //and at least 33% in each subject to pass . assume 3 subject and take marks as an input
        //from the user.

        /*Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks in Phy:");
        int m1 = sc.nextByte();
        System.out.println("Enter your marks in Che:");
        int m2 = sc.nextByte();
        System.out.println("Enter your marks in Math:");
        int m3 = sc.nextByte();

        float avg =(m1+m2+m3)/3.0f;
        if(avg>=40 && m1>=33 && m2>=33 && m3>=33){
            System.out.println("Conguratulation, You have been promoted");
        }
        else{
            System.out.println("Sorry, You have not been promoted!!");
        }

        //Que 3 Calculate income tax pad by an empoyee to the goverment
        System.out.println("Enter your income in lakhs per month");
        float tax = 0;
        float income = sc.nextFloat();
        if(income<2.5){
            tax = tax + 0;
        }
        else if(income>2.5f && income<=5f){
            tax = tax + 0.05f*(income - 2.5f);
        }
        else if(income>5f && income <=10f){
            tax = tax + 0.05f*(5.0f- 2.5f);
            tax = tax + 0.2f*(income - 5f);
        }
        else if(income>10f){
            tax = tax + 0.05f*(5.0f- 2.5f);
            tax = tax + 0.23f*(10.0f - 5f);
            tax = tax + 0.3f*(income - 10.0f);
        }
        System.out.println("The total tax paid by the employee is : "+tax);*/


        //Que 4 find out the day of the week
        Scanner k = new Scanner(System.in);
        /*System.out.println("Enter number:");
        int day = k.nextInt();
        switch(day){//inhance switch case.............
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
        }


        //Que 5 Whether a year entered by the user is a leap year or not.
        System.out.print("Enter the year[2000] :>> ");
        int year = k.nextInt();
        if((year-2000)%4==0){
            System.out.println("The given year "+year+" is leap year.");
        }
        else{
            System.out.println("The given year "+year+" is Not a leap year!!");

        }*/

        //Que 6 find out the type of website from the url
        System.out.println("Enter the website name:>> ");
        String web = k.next();
        if(web.endsWith(".org")){//here we secifie the line end with what
            System.out.println("[ "+web+" ] "+"This is an Organizational website.");//+web+This can create a clickebel link.....
        }
        else if(web.endsWith(".com")){
            System.out.println("[ "+web+" ] "+"This is an Commercial website.");
        }
        else if(web.endsWith(".in")){
            System.out.println("[ "+web+" ] "+"This is an Indian website.");
        }



    }
}