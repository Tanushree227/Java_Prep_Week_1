import java.util.Scanner;

public class problem9 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and cols: ");
        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] arr = new int[row][col];
        System.out.println("Enter elements in a 2D array: ");

        for(int i = 0; i < row; i++)
        {
            for(int j = 0; j < col; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        int[] unique = new int[row * col];
        int k = 0;
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {

                boolean found = false;

                for(int m = 0; m < k; m++) {
                    if(unique[m] == arr[i][j]) {
                        found = true;
                        break;
                    }
                }

                if(!found) {
                    unique[k++] = arr[i][j];
                }
            }
        }

        System.out.println("Unique Elements:");

        for(int i = 0; i < k; i++) {
            System.out.print(unique[i] + " ");
        }
        sc.close();
    }
}
