public class L27 {
    public static void main(String[] args){

        /*float[] MF = {23.4f,34.5f,45.5f,78.4f};//creating a float array
        String[] MS = {"Rahul","Pratik","Rohan","Samarth"};
        System.out.println(MF[2]);
        System.out.println(MS[2]);*/

        System.out.println("Printing array using for loop");
        int[] marks = {10,20,30,40,50,60};
        System.out.println(marks.length);//gives length of array marks
        for (int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
        }

        System.out.println("Printing array in reverse order");
        for(int i=marks.length-1;i>=0;i--){
            System.out.println(marks[i]);
        }
        System.out.println("Displaying the array using (for-each loop)");
        for (int element: marks){
            System.out.println(element);
        }

    }
}
