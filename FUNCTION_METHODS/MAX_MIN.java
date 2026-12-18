package FUNCTION_METHODS;
//1. Define two methods to print
// the maximum and the minimum number respectively among three numbers entered by the user.


import java.util.Scanner;

class NUM{
    void MAX_NUM(int a,int b,int c){
        if( a > b && a > c){
            System.out.println("A IS GREATER");
        }
        else if (b > a && b > c) {
            System.out.println("B IS GREATER");
        }
        else if ( c > a && c > b) {
            System.out.println("C IS GREATER");
        }
        else {
            System.out.println("ERROR IN THE INPUT");
        }



    }


    void MIN_NUM(int a,int b,int c){
        if( a < b && a < c){
            System.out.println("A IS SMALLER");
        }
        else if (b < a && b < c) {
            System.out.println("B IS SMALLER");
        }
        else if ( c < a && c < b) {
            System.out.println("C IS SMALLER");
        }
        else {
            System.out.println("ERROR IN THE INPUT");
        }

    }
}





public class MAX_MIN {

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print(" ENTER  A :");
         int a = sc.nextInt();

         System.out.print(" ENTER  B :");
         int b = sc.nextInt();

         System.out.print(" ENTER  C :");
         int c = sc.nextInt();

         NUM n = new NUM();

         n.MAX_NUM(a,b,c);
         n.MIN_NUM(a,b,c);


    }
}
