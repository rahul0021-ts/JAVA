abstract class Parent2{
    //This class is just a standerd for other class to make a concreat classes
    public Parent2(){
        System.out.println("Mai Base2 ka Constructor hoon");
    }
    public void sayhello(){
        System.out.println("Hello");
    }
    abstract public void greet();//Parent class say to his child classes that override this abstract method on your own as you want....
    abstract public void greet2();
}

class child2 extends Parent2{
    @Override
    public void greet() {
        System.out.println("Good Morning");
    }
    public void greet2() {
        System.out.println("Good Afternoon");
    }
}

abstract class Child3 extends Parent2{
    public void th(){
        System.out.println("I am Good");
    }

}
public class L53 {
    public static void main(String[] args) {
        //Parent2 p = new Parent2(); Not possible Error
        //Child3 ce = new Child3(); Not PossibleError
        // This not possible like this only if its abstract method is implimented...
        //we don't make object of abstract class we just use it to make other class and then make object of these other classes
        child2 c = new child2();//This is possible!! becouse it is a child of an abstract class

    }
}
