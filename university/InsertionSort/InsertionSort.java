import java.util.Arrays;
import java.util.Random;

public class InsertionSort {
    public static void main(String[] args) {
        // create an array of random numbers
        int randomNumbers[] = new int[30];
        Random rnd = new Random();
        for (int i = 0; i < randomNumbers.length; i++) {
            randomNumbers[i] = rnd.nextInt(100);
        }
        printArr(randomNumbers);
        insertionSort(randomNumbers);
        printArr(randomNumbers);

    }


    public static void insertionSort(int arr[]) {
        for (int j = 1; j < arr.length; j++) {
            int key = arr[j];
            int i = j - 1;

            while (i >= 0 && arr[i] > key) {
                arr[i + 1] = arr[i];
                i--;
            }
            arr[i + 1] = key;
        }
    }

    public static void printArr(int arr[])
    {
        System.out.println(Arrays.toString(arr));
    }

}