import java.util.Scanner;

public class problem5 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter loan amount: ");
        double loanAmount = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        System.out.println("\n Interest Rate \t Monthly Payment \t Total Payment");
        for(double rate = 5.0; rate <= 8.0; rate += 0.125)
        {
            double mRate = rate / 1200;
            double power = Math.pow(1 + mRate, years * 12);
            double monthlyPayment = loanAmount * mRate * power / (power -1);
            double totalPayment = monthlyPayment * years * 12;

            System.out.printf("%.3f%%\t\t\t\t%.2f\t\t\t\t%.2f\n", rate, monthlyPayment, totalPayment);
        }
        sc.close();
    }
}
