package FUNCTION_METHODS;

import java.util.Scanner;

//Write a program that will ask the user to enter his/her marks (out of 100).
//Define a method that will display grades according to the marks entered as below:
//
//
//Marks        Grade
//91-100         AA
//81-90          AB
//71-80          BB
//61-70          BC
//51-60          CD
//41-50          DD
//<=40          Fail
class MARK{
    void ma(int n){
         if( n >= 91 ){
             System.out.println("GRADE : AA");
         }
         else if( n >= 81 ){
             System.out.println("GRADE :  AB ");
         }
         else if( n >= 71 ){
             System.out.println("GRADE : BB  ");
         }
         else if( n >= 61 ){
             System.out.println("GRADE : BC  ");
         }
         else if( n >= 51 ){
             System.out.println("GRADE :   CD ");
         }
         else if( n >= 41 ){
             System.out.println("GRADE : DD ");
         }
         else if( n <= 40 ){
             System.out.println("GRADE : FAIL ");
         }
         else {
             System.out.println("input error");
         }
    }

}




public class MARKS {
   public static void main() {
       Scanner in = new Scanner(System.in);
       System.out.print("ENTER PERCENTAGE : ");
       int n = in.nextInt();

       MARK M = new MARK();

       M.ma(n);


    }
}
