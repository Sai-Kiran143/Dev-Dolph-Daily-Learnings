public class ExcepHndling {
    public static void main(String[] args) {
        int i = 0;
        int j = 20;
        try {
            int result = i / j;
            if (result == 0) {
                throw new ArithmeticException("\nResult Cannot be Zero");

            }
        }
        catch (Exception e){
            System.out.println("Went Wrong"+e);
        }
    }
}

