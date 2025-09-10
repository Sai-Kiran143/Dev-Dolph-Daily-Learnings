class Man {
    public void status() {
        System.out.println("He is a Human");
    }
}
    class Rich extends Man{
        public void status(){
            System.out.println("He is Rich Man");
        }
    }
    class Poor extends Rich{
    public void status(){
        System.out.println("He is Poor");
    }
    }



public class DynmDisptc {
    public static void main(String[] args) {
        Man man=new Man();
        man.status();
        man=new Rich();
        man.status();
        man=new Poor();
        man.status();
    }
}
//we are deciding which method to cal in runtime using method reference of Parent class.This is called Dynamic Method dispatch