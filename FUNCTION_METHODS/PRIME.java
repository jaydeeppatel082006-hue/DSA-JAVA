package FUNCTION_METHODS;


import java.util.Scanner;

class Pri{
    void Pr(int n){
        if(n <=1){
            System.out.println(n+ " IS NOT A PRIME NUMBER");
            return;
        }
        for(int i = 2; i < n ;i++) {
            if (n % i == 0) {
                System.out.print(n + " IS NOT A PRIME NUMBER");
                return;
            }
        }
        System.out.println(n + " IS A PRIME NUMBER");

        }

    }


public class PRIME {
   public static void main() {
       Scanner sc = new Scanner(System.in);
       Pri p = new Pri();

       System.out.print("ENTER A NUMBER: ");
       int n = sc.nextInt();

       p.Pr(n);
   }


}
