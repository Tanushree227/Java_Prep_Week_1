import java.util.Scanner;

public class Arrays {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        //primitive array
        int[] id = {10, 20, 30, 40, 50, 60};
        System.out.print("Primitive Array: ");
        for(int n: id)
        {
            System.out.print(n+ " ");
        }
        System.out.println();

        //reference array
        String[] avengers = {"Hulk", "Thor", "IronMan", "Captain America", "Black Widow", "Hawkeye"};
        System.out.print("Reference Array: ");
        for(String s: avengers)
        {
            System.out.print(s+ " ");
        }
        System.out.println();

        //Initializing and Traversing in a user input array
        int[] arr = new int[5];
        System.out.println("Enter elements in an array: ");
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.print("Elements in an Array: ");
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i]+ " ");
        }
        sc.close();
    }
}
