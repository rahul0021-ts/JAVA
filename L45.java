//Inheritence in java
class Base{
    int x;
    public int getX(){
        return x;
    }

    public void setX(int x){
        System.out.println("I am in base and setting X now");
        this.x=x;
    }
}
class Derived extends Base{
    int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
public class L45 {
    public static void main(String[] args) {
        //Creating an object of base class
        Base b = new Base();
        //Creating an object of derived class
        Derived d = new Derived();

        b.setX(12);
        System.out.println(b.getX());

        d.setX(34);
        System.out.println(d.getX());


    }
}
