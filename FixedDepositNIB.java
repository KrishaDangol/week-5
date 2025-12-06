import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixedDepositNIB
{
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean repeat = true;

        System.out.println("========== Nepal Investment Bank - FD Calculator ==========");

          while (repeat) {
            System.out.print("Enter deposit amount (min Rs. 1000): ");
            double P = sc.nextDouble();
            if (P < 1000) {
                System.out.println("Amount must be at least Rs. 1000.");
                continue;
            }
            System.out.print("Enter duration in years (max 5): ");
            int years = sc.nextInt();
            if (years < 1 || years > 5) {
                System.out.println("Duration must be between 1 and 5 years.");
                continue;
            }
            System.out.print("Enter annual interest rate (8%–12%): ");
            double AnnualRate = sc.nextDouble();
            if (AnnualRate < 8 || AnnualRate > 12) {
                System.out.println("Annual rate must be between 8% and 12%.");
                continue;
            }
            double MonthlyRate = (AnnualRate / 100 / 12);

            int months = years * 12;
            double A = P * Math.pow(1 + MonthlyRate, months);
            double feeRate = 0.005;
            double fee = P * feeRate;
            double FinalAmount = A - fee;
            
           System.out.println("\n---------- FD Calculation Summary ----------");
            System.out.printf("Principal (P): Rs. %.2f%n", P);
            System.out.printf("Annual Rate: %.2f%%%n", AnnualRate);
            System.out.printf("Monthly Rate: %.6f%n", MonthlyRate);
            System.out.printf("Duration: %d years (%d months)%n", years, months);
            System.out.printf("Maturity Amount (A): Rs. %.2f%n", A);
            System.out.printf("Processing Fee (0.5%%): Rs. %.2f%n", fee);
            System.out.printf("Final Amount Received: Rs. %.2f%n", FinalAmount);
            System.out.println("--------------------------------------------");


            System.out.print("\nDo you want to calculate another FD? (yes/no): ");
             String ans = sc.next();
             if (!ans.equalsIgnoreCase("yes")) {
                repeat = false;
            }
        }

        System.out.println("\nThank you for using the NIB Fixed Deposit Calculator!");
    }
}

      

           
            
               
        

            
          
          
           

           

      

