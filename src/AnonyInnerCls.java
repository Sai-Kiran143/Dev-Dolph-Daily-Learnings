class An{
    public void show(){
        System.out.println("Inside a Class");
    }
}
public class AnonyInnerCls {
    public static void main(String[] args) {
        An an = new An(){
            public  void show() {
            System.out.println("Inside anonymous class");
        }

        };
        an.show();
    }
}