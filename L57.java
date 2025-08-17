//Interfaces example and Default Methods
interface MyCamera{
    void takeSnap();
    void recordVideo();
    //The private greet is can not use out side of  the interface.....
    //This only use in the default method in side the interface....
    private void greet(){
        System.out.println("Good Morning");
    }
    //if any one of this method is define here and not impliment in the class than this will throw an Error......
    //ex-
    //void recourd4kvideo();
    //The solution for this is that we can impliment this method in this same interface
    //but this will be define in default formate in the interafce using default keyword
    default void recourd4Kvideo(){
        greet();//This will be run in the extended class now......
        System.out.println("recourding 4K video.......");
    }
}

interface MyWifi{
    String[] getnetwork();
    void connectToNetwork(String network);
}
class Mycellphone{
    void callNumber(int phoneNumber){
        System.out.println("Calling "+phoneNumber);
    }
    void pickCall(){
        System.out.println("Connecting......");
    }
}

class MySmartphone extends Mycellphone implements MyWifi, MyCamera{
    public void takeSnap(){
        System.out.println("Taking snap");
    }

    public void recordVideo(){
        System.out.println("Taking video...");
    }
    //If we create same method in main class then this will be exsecute but the same method in the interface not work
    //so if we overwrite the method only the main class will work not the interface one
    //public void recourd4Kvideo(){
    //    System.out.println("Taking an snap and recourding 4K video.......");
    //}


    @Override
    public String[] getnetwork() {
        System.out.println("Getting List of Networks");
        String[] networkList = {"Rahul" , "Pratik" , "Samarth"};
        return networkList;
    }

    @Override
    public void connectToNetwork(String network) {
        System.out.println("Connecting to " + network);
    }
}
public class L57 {
    public static void main(String[] args) {
        MySmartphone as = new MySmartphone();
        String[] ar = as.getnetwork();
        //as.greet();//Throws an Error becouse it is private method
        as.recourd4Kvideo();
        for(String item:ar){
            System.out.println(item);
        }

    }
}
