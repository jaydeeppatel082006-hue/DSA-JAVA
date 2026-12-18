package FUNCTION_METHODS;
//Define a method that returns the product of two numbers entered by user.

import java.util.Scanner;

class Mul{
    int ti(int a,int b){
        return a*b;
    }
}
public class PRODUCT {
   public static void main() {
       Scanner sc = new Scanner(System.in);

       System.out.print("ENTER A : ");
       int a = sc.nextInt();

       System.out.print("ENTER B : ");
       int b = sc.nextInt();

       Mul M = new Mul();


       int c = M.ti(a,b);

       System.out.print("THE PRODUCT OF TWO NUMBERS IS : "+ c);


    }
}
