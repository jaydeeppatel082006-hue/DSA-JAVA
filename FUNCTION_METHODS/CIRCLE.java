package FUNCTION_METHODS;

import java.util.Scanner;



class CIR{
    int Area(int r){

        return (int)(3.14*(r*r));
    }
    int Cir(int r){


        return (int)(2*3.14*(r));

    }

        }

//Write a program to print the circumference and area of a circle
// of radius entered by user by defining your own method.
public class CIRCLE {
   public static void main() {
       Scanner sc = new Scanner(System.in);
       System.out.print("ENTER RADIUS OF CIRCLE : ");
       int r = sc.nextInt();

       CIR ar = new CIR();

       int AREA_OF_CIRCLE = ar.Area(r);
       System.out.println("THE AREA OF CIRCLE IS :"+(AREA_OF_CIRCLE));

       int C_OF_CIRCLE = ar.Cir(r);
       System.out.println("THE CIRCUMFERENCE OF CIRCLE IS : "+(C_OF_CIRCLE));
    }
}
