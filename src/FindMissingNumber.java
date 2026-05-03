import java.util.HashSet;

public class FindMissingNumber {
    public static void main(String[] args) {
//        int[] arr = {0, 1};
        int[] arr = {0,3,2};
//        int missingNumber = findMissingNu(arr);
//        int missingNumber = findMissingTwo(arr);
        int missingNumber = findMissingUsingSumAll(arr);
        System.out.println("missing number is " + missingNumber);
    }

    private static int findMissingNu(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int x : arr) {
            set.add(x);
        }
        for (int i = 0; i <= arr.length; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return -1;
    }

    // this required extra arr
    private static int findMissingTwo(int[] arr) {
        int[] temp = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            temp[arr[i]] = 1;
        }
        for (int i = 0; i <= arr.length; i++) {
            if (temp[i] == 0) {
                return i;
            }
        }
        return -1;
    }

    // interviewer favourite
    private static int findMissingUsingSumAll(int[] arr) {
        int totalSum = 0;
        int len = arr.length;

        // formula for sum of all natural number form 1 to n [ sum = n * (n +1)/2 ]
        totalSum = len * (len + 1) / 2;

        int actualSum = 0;
        for (int n : arr) {
            actualSum = actualSum + n;
        }
        return totalSum - actualSum;
    }

    // do using xor
}
