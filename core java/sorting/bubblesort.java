
//sorting using bubble sorting algorithm 
import java.util.Scanner;

public class bubblesort {

    public static void bubble_sort(int[] arr) {

        for (int i = arr.length - 1; i >= 1; i--) {
            boolean swapped = false;

            for (int j = 0; j < i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // declaration of array
            System.out.print("Enter size of array: ");
            int size = sc.nextInt();

            int[] arr = new int[size];

            // input of array
            for (int i = 0; i < arr.length; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                arr[i] = sc.nextInt();
            }
            // pass the array to method
            bubble_sort(arr);

            // print the array
            System.out.println("Sorted Array:");

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
