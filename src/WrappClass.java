public class WrappClass {
    public static void main(String[] args) {
        int num=7;
        Integer num1=new Integer(num);//Boxing
        //Integer num1=num; It is a AutoBoxing
        //int num2=Integer.valueOf(num1); unboxing
        int num2=num1;//autoUnboxing
        System.out.println(num2);
        String str="12";
        int num3=Integer.parseInt(str);
        System.out.println(num3*2);

    }
}
