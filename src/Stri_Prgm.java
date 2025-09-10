public class Stri_Prgm {
    public static void main(String[] args) {
        String str="Navin";//Constant
        str=str+" Reddy";//it is not be in same location it creates another str with different address with value Navin Reddy
        System.out.println(str);
    }
}
//Strings are default Immutable
//If you want to change we have two classes of StringBuffer and String Builder