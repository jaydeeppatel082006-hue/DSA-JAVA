package FUNCTION_METHODS;
 //A person is eligible to vote if his/her age is greater than or equal to 18.
// Define a method to find out if he/she is eligible to vote.
import java.util.Scanner;

class CONDITION_S{
    void con_s(int n){

        if( n >= 18 && n <= 140){
            System.out.println("YOU ARE ELIGIBLE TO VOTE");
        }
        else if ( n < 18 && n > 0) {
            System.out.println("YOU ARE NOT ELIGIBLE TO VOTE");


        }
        else {
            System.out.println("ERROR");
        }
    }
}

public class VOTE {
  public  static void main() {

      Scanner sc = new Scanner(System.in);
      CONDITION_S co = new CONDITION_S();

      System.out.print("ENTER YOUR AGE : ");
      int n = sc.nextInt();

      co.con_s(n);


    }
}
