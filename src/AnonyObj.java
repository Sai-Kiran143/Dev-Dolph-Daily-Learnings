class Demo{
    public void show(){
        System.out.println("in show method");
    }
}
public class AnonyObj {
    public static void main(String[] args) {
        new Demo().show();;//when we cal it again and again it will create a new object everytime you use new Demo()
    }
}
