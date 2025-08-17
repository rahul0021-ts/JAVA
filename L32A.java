public class L32A {
    static void Gm(){
        System.out.println("GoodMorning Sir!");
    }
    static void change(int a){
        a=98;
    }
    static void change2(int[] arr){
        arr[0]=98;
    }
    public static void main(String[] args){
        //Gm();
        //case1
        //int x= 45;
        //change(x);
        //System.out.println("The value of x after runing change is ->" + x);//it does not change it remain 45
        //becouse there only a copy of 45 is sent so any thing done with this does not effect on original

        //case 2
        int[] marks = {52,73,77,89,98,94};
        System.out.println("Before-> "+marks[0]);
        change2(marks);
        System.out.println("The value of marks 1st element after runing change2 is ->" + marks[0]);
        //here the value is change becouse of the copy we sent as a marks is not an data but it is a reference to the
        //Array so the copy of reference and reference they point at same memory location
        // So the data will be change here in Array.
        //in marks the address will be store for reference

    }
}
