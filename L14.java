import java.util.Scanner;
public class L14{
    public static void main(String[] args){
        String name = "Rahul";
        System.out.println(name);

        int value = name.length();
        System.out.println(value);

        String lstring = name.toLowerCase();
        System.out.println(lstring);

        String ustring = name.toUpperCase();
        System.out.println(ustring);

        String nontrmstring = "            Rahul      ";
        System.out.println(nontrmstring);
        System.out.println(nontrmstring.trim());//trim use to remove exsess spaces
        //OR
        String trmstring = nontrmstring.trim();
        System.out.println(trmstring);

        System.out.println(name.substring(2));//Rahul[01234] then it print from index 2[234]
        System.out.println(name.substring(2,4));//Rahul[01234] then it print from index 2 to 3[23] 4 is not consider for consideration you have to give 5

        String N = "Harry";
        System.out.println(N.replace('r','p'));
        //System.out.println(N.replace('r','ier'));

        System.out.println(N.startsWith("Har"));//returns true
        System.out.println(N.endsWith("d"));//returns false

        System.out.println(N.charAt(2));//gives 'r'

        System.out.println(N.indexOf("r"));//gives 2 for firstly occur//if match not found it returns -1

        String modifideN = "Harryrry";
        System.out.println(modifideN.indexOf("rry"));//gives 2
        System.out.println(modifideN.indexOf("rry",4));//gives 5

        System.out.println(modifideN.lastIndexOf("rry"));//gives last occurens
        System.out.println(modifideN.lastIndexOf("rry",4));//gives last occurens in first range of 4

        System.out.println(N.equals("Harry"));//returns true becouse N = "Harry"
        System.out.println(N.equals("harry"));//returns false becouse N = "Harry"

        System.out.println(N.equalsIgnoreCase("HARRY"));
        System.out.println(N.equalsIgnoreCase("harry"));

        //System.out.println("I am escape sequence " double quote");//gives error
        //Note : it is use when we have to add double quote in the print statement but its missunderstand the notation
        System.out.println("I am escape sequence \" double quote");
        System.out.println("I am escape sequence \\ back slash");











    }
}