// libraries to include

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// merge sort is a popular sorting algorithm known for its efficiency and stability.
// it follows the Divide and Conquer approach.
// it works by recursively dividing the input array into two halves, recursively sorting the two
// halves and finally merging them back together to obtain the sorted array.

// 1. divide 2. conquer 3. merge

class MergeSort
{

  // the maestro
  public static void
  main (String[] args)
  {

    // init scanner
    Scanner scn = new Scanner (System.in);

    // use scanner to get user input for array length
    System.out.println (
        "Please insert a value regarding the length of the random array that'll be created:");
    int arrLen = scn.nextInt ();
    scn.close ();

    // create the array with random values
    int[] arr = createRandomArr (arrLen);

    // print the array as string
    System.out.println (Arrays.toString (arr));

    // merge sort
    mergeSort (arr, 0, arr.length - 1);

    // print new array
    System.out.println (Arrays.toString (arr));
  }

  // create a random array to use in the merge sort algorithm
  static int[]
  createRandomArr (int arrLen)
  {

    // init
    int[] arr = new int[arrLen];
    Random rndm = new Random ();

    // create random values and pass in regarding the index value
    for (int i = 0; i < arrLen; i++)
      {
        arr[i] = rndm.nextInt (100);
      }

    return arr;
  }

  static void
  mergeSort (int[] arr, int startingIndex, int endingIndex)
  {

    if (startingIndex < endingIndex)
      {

        int middleIndex = (startingIndex + endingIndex) / 2;

        mergeSort (arr, startingIndex, middleIndex);
        mergeSort (arr, middleIndex + 1, endingIndex);

        merge (arr, startingIndex, middleIndex, endingIndex);
      }
  }

  static void
  merge (int[] arr, int startingIndex, int middleIndex, int endingIndex)
  {

    // rename for a better understanding of the code
    int leftEndIndex = middleIndex;
    int rightEndIndex = endingIndex;

    // init arrays
    int[] leftArray = new int[leftEndIndex - startingIndex + 2];
    int[] rightArray = new int[rightEndIndex - middleIndex + 1];

    // set sentinel_values
    int SENTINEL_VALUE = 999999999;

    leftArray[leftEndIndex - startingIndex + 1] = SENTINEL_VALUE;
    rightArray[rightEndIndex - middleIndex] = SENTINEL_VALUE;

    // place values inside the left array
    for (int i = startingIndex, counter = 0; i <= leftEndIndex; i++, counter++)
      {
        leftArray[counter] = arr[i];
      }

    // place values inside the right array
    for (int i = leftEndIndex + 1, counter = 0; i <= rightEndIndex; i++, counter++)
      {
        rightArray[counter] = arr[i];
      }

    // init counters for each array
    int leftCounter = 0;
    int rightCounter = 0;

    // now actually merge
    for (int counter = startingIndex; counter <= endingIndex; counter++)
      {
        if (leftArray[leftCounter] >= rightArray[rightCounter])
          {
            arr[counter] = rightArray[rightCounter];
            rightCounter += 1;
          }

        else
          {
            arr[counter] = leftArray[leftCounter];
            leftCounter += 1;
          }
      }
  }
}