public class While_Stmt {
    public static void main(String[] args) {
        int i = 1;
        int j=1;
        while (i < 10) {
            System.out.println("Hello " + i);
            i++;
        }
        do {
            System.out.println("Hi");
            j++;
        }
        while(j<=4);
    }
}
