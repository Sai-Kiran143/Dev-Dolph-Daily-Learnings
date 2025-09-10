class A{
   public A(){
       System.out.println("In Default A Constructor");
    }
}
class B extends A{
    public B(){
        //super();It is invisible but it calls the Parent Constructor

        System.out.println("In Default B Constructor");
    }
    public B(int n){
        this();
        System.out.println("Parameterized Constructor in B");
    }
}
public class SupKey {
    public static void main(String[] args) {
        B b=new B(2);
    }


}
