public class Mthd_Ovrldng {
    public int add(int n1,int n2){
        return n1+n2;
    }
    public int add(int n1,int n2,int n3){
        return n1+n2+n3;
    }
    public double add(double n1,int n2){
        return n1+n2;
    }

    public static void main(String[] args) {
        Mthd_Ovrldng mthd_ovrldng=new Mthd_Ovrldng();
        int r=mthd_ovrldng.add(1,2);
        System.out.println(r);
    }
}
