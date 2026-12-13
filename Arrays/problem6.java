import java.util.Scanner;

public class problem6 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Input " + n + " Integers");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++)
        {
            b[i] = a[n-1-i];
        }

        System.out.println("Contents of the two arrays: ");
        for(int i = 0; i < n; i++)
        {
            System.out.println(a[i]+ "\t" +b[i]);
        }

        sc.close();
    }
}
