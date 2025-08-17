
abstract class pen{
    abstract void write();
    abstract void refill();
}

class Fountainpen extends pen{
    @Override
    void write() {
        System.out.println("Write");
    }

    @Override
    void refill() {
        System.out.println("Refill");
    }

    void chaneNib(){
        System.out.println("Changing the nib");
    }
}

interface Animal{
    void sleep();
    void eat();

}

class Monkey{
    void jump(){
        System.out.println("Jumping");
    }

    void bite(){
        System.out.println("Biting");
    }
}

class Human extends Monkey implements Animal{
    public void sleep(){
        System.out.println("Sleeping");
    }
    public void eat(){
        System.out.println("Eating");
    }
    void Speek(){
        System.out.println("Hello!!");
    }


}
public class L60PS {
    public static void main(String[] args) {
        //Problem No 1
        //Ceate an abstract class pen with methods write() and refil() ab abstract method
        //and create a class fountainpen with additional method change nib
        //Fountainpen pen = new Fountainpen();
        //pen.chaneNib();

        //Problem no 2
        //Create a class Monkey with jump() and Bite() method create a class human with inherits this
        //Monkey class and implements Basic Animal inteface with sleep() and eat() methods
        //Also demonstrat polymorphisum

        Human h = new Human();
        h.eat();
        h.sleep();
        h.bite();
        h.jump();

        Monkey m1 = new Human();
        //m1.Speek();//--->Can not use speak method becouse the reference is monkey which does not have speek method
        m1.bite();

        Animal a = new Human();//Polymorphisum
        //a.speek();--->Throws an Error
        a.eat();
        a.sleep();


    }
}
