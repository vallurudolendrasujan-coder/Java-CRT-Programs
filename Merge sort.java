import java.util.*;

public class Mergesorting {

    public static void merge(int arr[], int low, int mid, int high) {
        int s1 = mid - low + 1;
        int s2 = high - mid;

        int[] Left = new int[s1];
            Left[i] = arr[low + i];
        }
        for (int j = 0; j < s2; j++) {
            Right[j] = arr[mid + 1 + j];
        }

        int l = 0, r = 0, k = low;

        while (l < s1 && r < s2) {
            if (Left[l] <= Right[r]) {
                arr[k++] = Left[l++];
            } else {
                arr[k++] = Right[r++];
            }
        }

        while (l < s1) {
            arr[k++] = Left[l++];
        }

        while (r < s2) {
            arr[k++] = Right[r++];
        }
    }

    public static void mergeSort(int arr[], int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }
    }

    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original array: " + Arrays.toString(arr));
        mergeSort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}