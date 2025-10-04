package Java;
import java.util.*;

public class CheckPrime {
    public static void main(String args[]){
        int num;
        if(args.length==0){

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter a number :");
            num = sc.nextInt();
        }else {
            num = Integer.parseInt(args[0]);
        }

        boolean isPrime = true;

        if(num <= 1){
            isPrime = false;
        }else {
            for(int i = 2; i < num; i++) {
                if(num%i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime){
            System.out.println(num + " is a prime number.");
        }
        else {
        System.out.println(num + " is not a prime number");
    }
    } 
}