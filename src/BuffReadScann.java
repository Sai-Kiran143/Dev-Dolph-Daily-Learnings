import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class BuffReadScann {
    public static void main(String[] args)  {
//        InputStreamReader inputStreamReader=new InputStreamReader(System.in);
//        BufferedReader bufferedReader=new BufferedReader(inputStreamReader);
        System.out.println("Enter a Number");
        Scanner scanner=new Scanner(System.in);
        int num=scanner.nextInt();
        System.out.println(num);
       scanner.close();
    }
}
