/*
PROBLEM-STATEMENT :
Given a sorted array arr[] of integers (in ascending order), rearrange the elements in-place to form a wave-like array.
An array is said to be in wave form if it satisfies the following pattern: arr[0] ≥ arr[1] ≤ arr[2] ≥ arr[3] ≤ arr[4] ≥ ...
In other words, every even-indexed element should be greater than or equal to its adjacent odd-indexed elements (if they exist).
*/

public class WaveArray_07 {

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        waveArray(arr);
        ArrayUtils.print(arr);
    }

    private static void waveArray(int[] arr) {
        for (int i = 0; i < arr.length -1 ; i += 2) {
            int temp = arr[i+1];
            arr[i + 1] = arr[i];
            arr[i] = temp;
        }
    }
}
