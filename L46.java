//Constructers in inheritence
class Base1{
    Base1(){
        System.out.println("I am an Constructer of base class");
    }
    Base1(int x){
        System.out.println("I am an Overloaded constructer with a value of a:"+ x);
    }

}

class Derived1 extends Base1{
    Derived1(){
        //super(0);//it is use to calling the base class overloaded constucter with a value 0 first insted of calling defoult contrucster of base class
        System.out.println("I am Constrcter of Derived class");
    }
    Derived1(int x, int y){
        super(x);//its mean thet take the x in the super class for the exsicution
        System.out.println("I am overloaded constucter of derived class with x and y as :"+ x+" , "+y);
    }

}

class ChildOfDerived1 extends Derived1{
    ChildOfDerived1(){
        System.out.println("I am child of derived1 constucter!!");
    }
    ChildOfDerived1(int x,int y,int z){
        super(x,y);//its mean that take the x and y in the super class for exsecution
        System.out.println("I am child of derived1 constucter with value of z:"+z);
    }

}
public class L46 {
    public static void main(String[] args) {
        //Base1 B= new Base1();
        //Derived1 D= new Derived1();
        //Derived1 D= new Derived1(14,9);
        //If we create a constructer of base class and cerated a object of derived class then it call the constucter of base class first then call the constucter of it self
        //ChildOfDerived1 C = new ChildOfDerived1();
        ChildOfDerived1 C = new ChildOfDerived1(12,13,15);



    }
}
