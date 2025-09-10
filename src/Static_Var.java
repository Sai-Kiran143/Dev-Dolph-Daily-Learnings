class Stat_Exm{
    static String name;
    int price;
    static {
        System.out.println("Hello");
    }
    public void show(){
        System.out.println("Name:"+name+" Price: "+price);
    }
}
public class Static_Var {
    public static void main(String[] args) {
        Stat_Exm statExm = new Stat_Exm();
        Stat_Exm.name="Apple";
        statExm.price=20000;
        statExm.show();
    }

}
