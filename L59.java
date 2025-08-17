//Polymorphism in interfaces
interface MyCamera2{
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("Good Morning");
    }
    default void recourd4Kvideo(){
        greet();
        System.out.println("recourding 4K video.......");
    }
}

interface MyWifi2{
    String[] getnetworks();
    void connectToNetwork(String network);
}
class Mycellphone2{
    void callNumber(int phoneNumber){
        System.out.println("Calling "+phoneNumber);
    }
    void pickCall(){
        System.out.println("Connecting......");
    }
}

class MySmartphone2 extends Mycellphone implements MyWifi2, MyCamera2{
    public void takeSnap(){
        System.out.println("Taking snap");
    }

    public void recordVideo(){
        System.out.println("Taking video...");
    }



    @Override
    public String[] getnetworks() {
        System.out.println("Getting List of Networks");
        String[] networkList = {"Rahul" , "Pratik" , "Samarth"};
        return networkList;
    }

    @Override
    public void connectToNetwork(String network) {
        System.out.println("Connecting to " + network);
    }
    public void sampleMeth(){
        System.out.println("Meth");
    }
}
public class L59 {
    public static void main(String[] args) {
        //here we useing reference of cam1(Mycamera2) and creating new object MySmartphone2
        //can only use camera methods
        MyCamera2 cam1 = new MySmartphone2();//this means that this is a smartphone but use it as a camera

        //Here we useing smartphone as a camera so we dont need the network here
        //so we cant acsses the network using cam1 object
        //cam1.getnetwork();//--->Not allowed
        //cam1.sampleMeth();//--->Not Allowed

        cam1.recourd4Kvideo();

        MySmartphone2 s = new MySmartphone2();//This object can acsses all of methods
        s.sampleMeth();
        s.recordVideo();
        s.getnetworks();

        s.callNumber(98);

    }
}
