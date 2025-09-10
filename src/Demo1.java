public class Demo1{
    public static void main(String[] args) {
        VeryAdv advCalc=new VeryAdv();
       int r1= advCalc.add(2,3);
       int r2=advCalc.sub(20,10);
       int r3=advCalc.div(30,10);
       int r4=advCalc.mul(10,3);
       double r5=advCalc.power(3,2);
        System.out.println("r1:"+r1+" r2:"+r2+" r3:"+r3+" r4:"+r4+" r5:"+r5);
    }
}
//now client need total 4 operations that also include div,mul
//Multi level inheritance refers to Advcal is inheriting Cal and VeryAdv is inheriting AdvCal then all the properties in both Calc and AdvnCal is used in VeryAdv Calculator