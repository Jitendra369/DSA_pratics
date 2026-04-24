public class RotateArray_01 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int shift = 2;
        int i = 0;
        while (i < shift) {
            rotateArray(arr);
            i++;
        }

//        for (int j = arr.length - shift; j < arr.length -1; j++) {
//            System.out.println("start-value : "+j);
//            arr[ j ]
//        }

        printArray(arr);
    }

    private static void rotateArray(int[] arr) {
        int firstElement = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length -1 ] = firstElement;
    }

    public static void printArray(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
