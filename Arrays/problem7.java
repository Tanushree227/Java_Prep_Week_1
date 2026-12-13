import java.util.Scanner;

public class problem7 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.println("Enter " +n+ " distinct numbers: ");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.print("Output: { ");
        boolean first = true;
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(a[i] > a[j])
                {
                    if(!first)
                    {
                        System.out.print(", ");
                    }
                    System.out.print("(" + a[i] + " , " + a[j] + ")");
                    first = false;
                }
            }
        }
        System.out.println("}");

        sc.close();
    }
}
