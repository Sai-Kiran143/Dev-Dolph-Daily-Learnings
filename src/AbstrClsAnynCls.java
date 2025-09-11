abstract class AbAny{
    public abstract void show();
}

public class AbstrClsAnynCls {
    public static void main(String[] args) {
        AbAny abAny = new AbAny() {
            @Override
            public void show() {
                System.out.println("Hello");

            }
        };
        abAny.show();
    }
}
