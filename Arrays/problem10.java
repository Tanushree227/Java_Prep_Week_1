import java.util.Scanner;

public class problem10 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        double[] arr = new double[n];
        double sum = 0;

        System.out.println("Enter the elements of an array: ");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextDouble();
            sum = sum + arr[i];
        }
        double mean = sum / n;
        System.out.println("Mean = " +mean);
        System.out.println("Mean - Element:");
        for(int i = 0; i < n; i++)
        {
            System.out.print(mean - arr[i]+ " ");
        }
        sc.close();
    }
}
