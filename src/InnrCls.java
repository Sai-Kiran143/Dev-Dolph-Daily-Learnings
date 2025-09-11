class C{
    public void show() {
        System.out.println("Outer clas Show");
    }
        class D{
            public void display(){
                System.out.println("Inner Class display");
            }
        }
    }

public class InnrCls {
    public static void main(String[] args) {
        C c=new C();
        c.show();
        //c.display->its not possible because Inner class methods cannot be called using Outer class
        C.D b=c.new D();
        b.display();
    }
}
