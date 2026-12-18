package FUNCTION_METHODS;

//Define a program to find out whether a given number is even or odd.
import java.util.Scanner;

class num{
    void E_O(int n){

        if ( n % 2 == 0 ){
            System.out.println("NUMBER IS EVEN");
        }
        else if ( n % 2 == 1) {
            System.out.println("NUMBER IS ODD");
        }
        else {
            System.out.println("INPUT   ERROR ");
        }


    }
}

public class EVEN_ODD {
   public static void main() {
       Scanner sc = new Scanner(System.in);

       System.out.print("ENTER A NUMBER :");
       int n = sc.nextInt();

       num nu = new num();

       nu.E_O(n);

    }
}
