//Abstract vs Interfaces

interface Bicycle{
    int a = 45;//defoult this value is final
    void applyBrake(int decrement);
    void speedup(int increment);
}
//Here we can implement more than one interfaces
interface HornBicycle{
    void bolwHornK3g();
    void bolwHornmhv();//This properties is already pubic so is not mendetory to write public.....
}
//here we cant extends more than one abstract class. so we use interfaces for inplementing more than one interfaces.
class AvonCycle implements Bicycle , HornBicycle{//Allowed more than one Interfaces.........

    void blowsHorn(){
        System.out.println("Pee Pee Poo Poo");
    }
    @Override
    public void speedup(int increment) {
        System.out.println("Applying SpeedUp");
    }

    @Override
    public void applyBrake(int decrement) {
        System.out.println("Applying Brake");

    }
    public void bolwHornK3g(){
        System.out.println("Hello Hello");
    }
    public void bolwHornmhv(){
        System.out.println("Hey Hey Hey ");
    }
}
public class L55 {
    public static void main(String[] args) {
        AvonCycle Cyclerahul = new AvonCycle();
        Cyclerahul.applyBrake(1);
        //You can create properties in interfaces
        System.out.println(Cyclerahul.a);
        //You can not modify the properties in the Interfaces as they are final
        //Cyclerahul.a = 65; Throw an Error

        Cyclerahul.bolwHornK3g();
        Cyclerahul.bolwHornmhv();

    }
}
