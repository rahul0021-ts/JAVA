class Circle1{
    public int radius;
    Circle1(){
        System.out.println("I am Circle Non parametarise constucter");
    }
    Circle1(int r){
        System.out.println("I am Circle parametarise constructer");
        this.radius = r;
    }
    public double area(){
        return Math.PI*this.radius*this.radius;
    }

}

class Cylinder2 extends Circle1{
    Cylinder2(int r, int h){
        super(r);
        System.out.println("I am Cylinder2 Prarametarise constucter");
        this.height = h;

    }
    public int height;
    public double Volume(){
        return Math.PI*this.radius*this.radius*this.height;
    }

}
public class L52PS {
    public static void main(String[] args) {
        //Problem 1 Create a class circle and use inheritance to create another class cylinder from it.
        //Circle1 obj1 = new Circle1(12);
        Cylinder2 obj2  = new Cylinder2(12,4);

        //Problem 2
        //Create a class Rectangle and use inheritance to create another class cuboid .
        //Try to rep ti as close to real world scenario as possible .

        //problem 3
        //Create methods for area and volume in 2 . also create getters and setters .




    }
}
