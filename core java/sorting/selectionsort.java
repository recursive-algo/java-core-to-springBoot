
// selection sorting algorithm
import java.util.Scanner;

public class selectionsort {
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

            // logic for selection sorting
            for (int i = 0; i <= arr.length - 2; i++) {

                int minIndex = i;
                for (int j = i; j <= arr.length - 1; j++) {
                    if (arr[j] < arr[minIndex]) {
                        minIndex = j;

                    }

                }
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;

            }
            // for printing sorted array
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
        }
    }
}
