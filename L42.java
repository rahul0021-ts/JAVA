//Constucter
class A{
    int rollno;
    String sname;
    public A(){//Defoult No parameter
        rollno = 23;
        sname= "Rahul";
    }
    public A(String M){//Parameterasies with parameter
        rollno = 54;
        sname = M;
    }
    public A(int g,String M){//Parameterasies with parameter
        rollno = g;
        sname = M;
    }
    void setrnum(int k){
        rollno = k;
    }
    void setname(String j){
        sname =j;
    }
    int getrnum(){
        return rollno;
    }
    String getname(){
        return sname;
    }

}

class L42{
    public static void main(String[] args) {
        //Here we also done constructer overloding
        A obj = new A("Pratik");//Passing the consucter parameter here
        A obj1 = new A();//Automatic Consucter creation
        A obj2 = new A(65,"Ramesh");
        //Automaticaly call the consucter if we dont initialize the values.
        //Parametarise constucter
        System.out.println("The Rollno is "+obj.getrnum());
        System.out.println("The Name is "+obj.getname());
        //defoult constucter
        System.out.println("The Rollno is "+obj1.getrnum());
        System.out.println("The Name is "+obj1.getname());
    }
}