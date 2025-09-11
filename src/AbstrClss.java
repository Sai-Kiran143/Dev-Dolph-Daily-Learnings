abstract class Car{
    public abstract void drive();
    public void playMusic(){
        System.out.println("Playing Music");
    }
}
class Swift extends Car{ //Concrete Class

    @Override
    public void drive() {//if we don't implement this we have to give abstract to this class too
        System.out.println("Driving a Car");

    }
}
public class AbstrClss {
    public static void main(String[] args) {


        Swift swift = new Swift();
        swift.playMusic();
        swift.drive();
    }
}