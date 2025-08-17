//Inheritance in Interfaces
interface sampleInterface{
    void meth1();
    void meth2();
}

interface ChildSampleInterface extends sampleInterface{
    void meth3();
    void meth4();
}
class MySampleClass implements ChildSampleInterface{
    @Override
    public void meth1() {
        System.out.println("I am Meth1");
    }

    @Override
    public void meth2() {
        System.out.println("I am Meth2");
    }

    @Override
    public void meth3() {
        System.out.println("I am Meth3");
    }

    @Override
    public void meth4() {
        System.out.println("I am Meth4");
    }
}
public class L58 {
    public static void main(String[] args) {


    }
}
