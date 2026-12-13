import java.util.Scanner;

public class TwoEqualArrays
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the first array: ");
        int n1 = sc.nextInt();
        System.out.println("Enter the elements of the first array: ");
        int[] arr1 = new int[n1];
        for (int i = 0; i < n1; i++)
        {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter the number of elements in the second array: ");
        int n2 = sc.nextInt();
        System.out.println("Enter the elements of the second array: ");
        int[] arr2 = new int[n2];
        for (int i = 0; i < n2; i++)
        {
            arr2[i] = sc.nextInt();
        }
        if (n1 != n2)
        {
            System.out.println("The two arrays are not equal.");
        }
        else
        {
            boolean isEqual = true;
            for (int i = 0; i < n1; i++)
            {
                if (arr1[i] != arr2[i])
                {
                    isEqual = false;
                    break;
                }
            }
            if (isEqual)
            {
                System.out.println("The two arrays are equal.");
            }
            else
            {
                System.out.println("The two arrays are not equal.");
            }
        }
        sc.close();
    }
}