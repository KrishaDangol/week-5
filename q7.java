import java.util.Scanner;

/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        char choice='y';
        while(choice=='y' || choice=='Y'){
            System.out.println("enter first number:");
            double num1= scan.nextDouble();
              System.out.println("enter second number:");
            double num2= scan.nextDouble();
            System.out.println("enter operation (+,-,*,/) :");
            char operation =scan.next().charAt(0);
            double result=0;
            boolean valid= true;
            switch (operation) {
                case '+': 
                    result = num1 + num2; break;
                case '-':
                    result = num1 - num2; break;
                case '*':
                    result = num1 * num2; break;
                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        System.out.println("Error: Cannot divide by zero.");
                        valid = false;
                    }
                    break;
                default:
                    System.out.println("Invalid operation.");
                    valid = false;
            }

            if (valid) {
                System.out.println("Result = "+ result);
            {
            System.out.print("Do you want to continue? (y/n): ");
            choice = scan.next().charAt(0);
        }

        System.out.println("Program exited.");

        }
    }
}
    }       