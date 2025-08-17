import java.util.Scanner;

class Cylinder{
    //problem no 1
    //Create a class cylinder and use getters and setters to set its radius and height

    //problem no 2
    //Calculate its Surface area and volume of cylinder
    //Surface area total = 2 pi r h + 2 pi r^2
    //Surface area curved = 2 pi r h
    //Volume  =  pi r^2 h

    //problem no 3
    //set hight and radius using of constructer

    private int radius;
    private int hight;

    public Cylinder(int radius,int hight){
         this.radius = radius;
         this.hight = hight;
    }
    public double p;//insted of using this value you can use Math.PI [Mathametical constant] in the place of "p" for accurate value
    public Cylinder(){
        p=3.14;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getHight() {
        return hight;
    }

    public void setHight(int hight) {
        this.hight = hight;
    }
    public double tsa(){
        return ((2 * p * radius * hight)+(2* p * radius*radius));
    }
    public double csa(){
        return (2* p *radius*hight);
    }
    public double Vos(){
        return (p*radius*radius*hight);
    }
}
public class L44PS {
    public static void main(String[] args) {
        Cylinder mycylinder = new Cylinder(12,9);
        //Scanner sc = new Scanner(System.in);
        //System.out.println("Enter the hight:>");
        //int h = sc.nextInt();
        //System.out.println("Enetr the radius:>");
        //int r = sc.nextInt();
        //mycylinder.setHight(h);
        //System.out.println(mycylinder.getHight());
        //mycylinder.setRadius(r);
        //System.out.println(mycylinder.getRadius());
        System.out.println("The total surface area is "+mycylinder.tsa());
        System.out.println("The curved surface area is "+mycylinder.csa());
        System.out.println("The Volume of cylinder is "+mycylinder.Vos());


    }
}
