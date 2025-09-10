class A1{
    public int add(int n1,int n2){
        return n1+n2;
    }
}
class B1 extends A1{

    public int add(int n1,int n2){
        int result = super.add(n1, n2);
        System.out.println(result);
        return n1+n2+1;

    }
}
public class MethdOverdng {
    public static void main(String[] args) {
        B1 b1=new B1();
        int r1=b1.add(2,3);
        System.out.println(r1);
    }
}
