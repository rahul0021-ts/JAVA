//Method Overriding
//meth2 is Overriding
//meth2 is present in both class A and class B so if we created object of class A it can call meth2 of class A
//if we created object of class B then it call meth2 of class B
//if there is no meth2 in class B then it calls meth2 of class A
//This is the method Overriding Same name but different work in different classes
class A1{
    public int a;
    public int Rahul(){
        return 4;
    }
    public void meth2(){
        System.out.println("I am method 2 of class A");
    }
}
class B extends A1{
    public void meth2(){
        System.out.println("I am method 2 of class B");
    }
    public void meth3(){
        System.out.println("I am method 3 of class B");
    }

}
public class L48 {
    public static void main(String[] args) {
        A1 a = new A1();
        a.meth2();

        B b = new B();
        b.meth2();

    }
}
