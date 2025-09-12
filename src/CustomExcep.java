class CE extends Exception{
    public CE(String msg)
    {
        super(msg);
    }
}



public class CustomExcep {
    public static void main(String[] args) {

        int i = 0;
        int j = 10;
        try {
            int result = i / j;
            if (result == 0) {
                throw new CE("Custom Exception");
            }
        }
        catch (CE ce){
            System.out.println("Runtime exception"+ce);
        }
    }

}
