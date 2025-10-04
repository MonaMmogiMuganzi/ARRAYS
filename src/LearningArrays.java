//Learning Arrays
//Mona Mmogi Muganzi 61132028
//04/10/2028
//this program is about learning how to manipulate arays in different ways
/*
        Tasks:
        1. Identify index given a value {}
        2. Swap two values in an array.
        3. Sort an array in ascending and descending order.
        4. Linear search
        5. Binary search
        */
import java.util.*;
public class LearningArrays {
    public static void main(String[] args) {

        //task 1
        Scanner input = new Scanner(System.in);
        int[] list = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};
        System.out.println("Please input value: ");
        int value = input.nextInt();
        for (int i = 0; i < list.length; i++) {
            if (value == list[i]) {
                int indexed = i;
                System.out.println("The value is in " + indexed + " index");

            }
        }
//task 2
        int storedValue = list[3];
        list[3] = list[5];
        list[5] = storedValue;
        System.out.println("New array is " + Arrays.toString(list));

//task 3
        int[] newArray = new int[list.length];
        boolean[] alreadyUsed = new boolean[list.length];


        for (int i = 0; i < list.length; i++) {
            int smallestIndex = -1;
            for (int j = 0; j < list.length; j++) {
                if (!alreadyUsed[j]) {
                    if (smallestIndex == -1 || list[j] < list[smallestIndex]) {
                        smallestIndex = j;
                    }
                }
            }
            newArray[i] = list[smallestIndex];
            alreadyUsed[smallestIndex] = true;
        }
        System.out.println("arranged array in ascending order is:" + Arrays.toString(newArray));

        int[] newerArray = new int[list.length];
        boolean[] used = new boolean[list.length];
        for(int i = 0; i < list.length; i++) {
            int largestIndex = -1;
            for (int j = 0; j < list.length; j++) {
                if (!used[j]) {
                    if (largestIndex == -1 || list[j] > list[largestIndex]) {
                        largestIndex = j;
                    }
                }
            }
            newerArray[i] = list[largestIndex];
            used[largestIndex] = true;
        }
        System.out.println("arranged array in descending order is:" + Arrays.toString(newerArray));

//task 4

        System.out.println("Please input value: ");
        int digit = input.nextInt();
        for (int i = 0; i < list.length; i++) {
            if (digit == list[i]) {
                int indexed = i;

                System.out.println("The value is in " + indexed + " index");
            }
        }
        //task 5
        System.out.println("Please input value: ");
        int wantedNumber = input.nextInt();
        int left = 0;
        int right = newArray.length - 1;
        boolean found = false;

        while (left <= right) {
            int mid = (left + right) / 2; // middle index

            if (newArray[mid] == wantedNumber) {
                System.out.println("Found " + wantedNumber + " at index " + mid);
                found = true;
                break;
            } else if (newArray[mid] < wantedNumber) {
                left = mid + 1; // search right half
            } else {
                right = mid - 1; // search left half
            }
        }

        if (!found) {
            System.out.println(wantedNumber + " not found in the array.");
        }

    }
}
