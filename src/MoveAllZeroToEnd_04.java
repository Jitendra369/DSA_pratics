public class MoveAllZeroToEnd_04 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};
        int[] arr2 = {1, 2, 0, 4, 3, 0, 5, 0};
//        moveAllZeroToEnd(arr);
//        ArrayUtils.print(arr);

        moveAllZeroToEndOptiomizeV1(arr2);
        ArrayUtils.print(arr2);

    }

    private static void moveAllZeroToEndOptiomizeV1(int[] arr) {
        int i = 0;
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != 0) {
                arr[i++] = arr[j];
            }
        }
        while (i < arr.length) {
            arr[i++] = 0;
        }
    }

    private static void moveAllZeroToEnd(int[] arr) {
        if (arr.length == 0) {
            return;
        }

        int i = 0;
        int j = 0;
        while (j < arr.length) {
            if (arr[i] > 0 && arr[j] > 0) {
                i++;
                j++;
            } else if (arr[i] == 0 && arr[j] == 0) {
                j++;
            } else if (arr[i] == 0 && arr[j] > 0) {
                //swap logic
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j++;
            }
        }
    }
}
