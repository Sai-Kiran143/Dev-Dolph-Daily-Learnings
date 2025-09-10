public class Arith_Oper {
    public static void main(String[] args) {
         int num1=7;
          int num2=5;
//        int add=num1+num2;
//        int sub=num1-num2;
//        int div=num1/num2;
//        int mod=num1%num2;
//        int mul=num1*num2;
//        System.out.println("Addition:"+add+", Substraction:"+sub+", Division:"+div+", Modulus:"+mod+", Multiplication:"+mul);
        //shorter form without any another variable
//        int num1+=5;
//        int num1-=5;
//        int num1/=5;
//        int num1%=5;
//        int num1*=5;
          int pre_inc =++num1;
          int pre_dec=--num1;
          int post_inc=num2++;
          int post_dec=num1--;
        System.out.println(pre_inc+", "+pre_dec+", "+post_inc+","+post_dec);

    }
}
