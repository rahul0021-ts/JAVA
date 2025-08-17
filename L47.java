class Ekclss{
    int a;
    Ekclss(int a){
        //a = a; //This will throw an zero becouse it is confusise using both side a so we use this keyword for perfect reference actualy which "a" we called
        this.a=a;

    }

    public int getA() {
        return a;
    }

    public int returnone(){
        return 1;
    }
}
class Doclass extends Ekclss{
    Doclass(int c){
        super(c);//if we dont write super here this will throw an error becouse of defoult constructer is need to be in Ekclss
        //so here we specifey that we needto access the constructer with one paramerter there
        System.out.println("I am an constructer");

    }
}

public class L47 {
    public static void main(String[] args) {
        Ekclss e = new Ekclss(65);
        System.out.println(e.getA());
        Doclass D = new Doclass(5);
    }
}
