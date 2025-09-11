interface FI{
    void show();
}


public class FunctIntrfce {
    public static void main(String[] args) {
        FI fi=new FI() {
            @Override
            public void show() {
                System.out.println("In Show");
            }
        };
        fi.show();
    }
}
