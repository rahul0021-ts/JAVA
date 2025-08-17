//Access Modifiers
class MyEm{

    //int id;
    //String name;
    //When it is private then we can not access it directly
    //We have to access it using methods....
    private int id;
    private String name;

    public void satname(String n){
        name = n;//also you write this.name = n;
    }
    public void satid(int x){
        id = x;//also you use this.id=x;
    }
    public int getid(){
        return id;
    }
    public String getname(){
        return name;
    }
}
public class L40 {
    public static void main(String[] args) {
        MyEm Rahul = new MyEm();
        //Cant acces like that or directly
        //Rahul.id = 54;
        //Rahul.name = "Rahul";

        //Now accessing using methods.
        Rahul.satid(45);
        Rahul.satname("Rahul");
        System.out.println("The ID is "+Rahul.getid());
        System.out.println("The name is "+Rahul.getname());



    }
}
