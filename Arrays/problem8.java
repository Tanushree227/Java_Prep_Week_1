import java.util.Scanner;

public class problem8 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        double[][] arr = new double[rows][cols];

        System.out.println("Enter the array elements: ");
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                arr[i][j] = sc.nextDouble();
            }
        }

        double largest = arr[0][0];
        double smallest = arr[0][0];
        int maxRow = 0, maxCol = 0;
        int minRow = 0, minCol = 0;

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                if(arr[i][j] > largest)
                {
                    largest = arr[i][j];
                    maxRow = i;
                    maxCol = j;
                }

                if(arr[i][j] < smallest)
                {
                    smallest = arr[i][j];
                    minRow = i;
                    minCol = j;
                }
            }
        }
        System.out.println("\nThe largest element = " + largest + ", location = (" + maxRow + ", " + maxCol + ")");
        System.out.println("The smallest element = " + smallest + ", location = (" + minRow + ", " + minCol + ")");
        sc.close();
    }
}
