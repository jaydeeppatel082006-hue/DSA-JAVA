package FUNCTION_METHODS;
//Write a program to print the sum of two numbers entered by user by defining your own method.
import java.util.Scanner;

class AD{
    void s(){

        Scanner in = new Scanner(System.in);
        System.out.print("ENTER A: ");
         int a = in.nextInt();
        System.out.print("ENTER B: ");
         int b = in.nextInt();


        int c = a + b;

        System.out.print("SUM : "+ c);

    }
}




public class ADD {
    public static void main() {

        AD M = new AD();

       M.s();


    }
}
