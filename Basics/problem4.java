import java.util.Scanner;

public class problem4 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of hrs worked: ");
        double hrs = sc.nextDouble();
        System.out.print("Enter hourly rate: ");
        double rate = sc.nextDouble();
        double grossPay;

        if(hrs <= 40)
        {
            grossPay = hrs * rate;
        }
        else
        {
            grossPay = (40 * rate) + ((hrs - 40) * rate * 1.5);

        }
        System.out.printf("The total pay = %f%n", grossPay);
        sc.close();
    }
}
