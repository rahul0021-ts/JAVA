//Dynamic method Dispatch
class Phone{
    public void showtime(){
        System.out.println("The Time is 8am");
    }
    public void on(){
        System.out.println("Turning ON Phone!!");
    }
}

class Smartphone extends Phone{
    public void music(){
        System.out.println("Playing music.....");
    }
    public void on(){
        System.out.println("Turning ON SmartPhone!!");
    }
}
public class L49 {
    public static void main(String[] args) {
//        Phone obj = new Phone();//Allowed
//        Smartphone smobj = new Smartphone();//Allowed
//        obj.name();
//When here we write new the object is created at the run time
        Phone obj = new Smartphone();//Not throw an Error becouse Super class reference obj is can equel to sub class object (ALLOWED)
        //Smartphone obj1 = new Phone();// Throw an Error becouse sub class reference is not equel to super class object(NOT ALLOWED)

        obj.showtime();
        obj.on();//here it turnon smart phone becouse object is made of smart phone
        //Or remamber like if you pick up your phone(Smartphone) and turn on it is smart phone
        //is like Phone is also a phone and Smartphone is also a phone
        //it also called as run time polymorfisum
        //obj.music();Not allowed

    }
}
