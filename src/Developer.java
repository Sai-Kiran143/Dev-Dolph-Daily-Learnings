interface Computer{
    void code();
}
class Laptop implements Computer {


    public void code() { //before it used to be tight coupling like we send object through the classes and we decide which to use at the time of function cal we send as parameter but now we just creating interface and calling them without sending any parameters.we just need to cal which device we want to use
        System.out.println("Coding in a Laptop...");

    }
}
    class Desktop implements Computer{


        public void code() {
            System.out.println("Coding in Desktop");

    }
}
public class Developer {
    public static void main(String[] args) {
        Computer computer=new Laptop();
        Computer com=new Desktop();
        computer.code();
        com.code();
    }


}
