package Java;
// import java.util.*;

class AddTwoNumbers{
    public static void main(String args[]){

        // Scanner sc = new Scanner(System.in);

        // System.out.print("Enter first number: ");
        // int num1 = sc.nextInt();

        // System.out.print("Enter second number :");
        // int num2 = sc.nextInt();

        if(args.length < 2){
            System.out.println("Please provide two numbers as arguments");
            return ;
        }

        int num1 = Integer.parseInt(args[0]);

        int num2 = Integer.parseInt(args[1]);

        int sum = num1+num2;

        System.out.println("The sum of two numbers is " + sum);

    }

}