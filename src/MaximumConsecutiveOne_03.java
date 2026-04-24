public class MaximumConsecutiveOne_03 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 1, 1};
//        System.out.println("max conc 1's are  : "+ calculateMaxOneV1(arr));
        checkUsingPointer(arr);
    }

//    check using pointer
    private static int checkUsingPointer(int[] arr) {

        int count = 1;

        if (arr.length == 0){
            return -1;
        }
        // start from second index
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]){
                count++;
            }else{
                count = 1;
            }
        }
        return count;
    }

    private static int calculateMaxOneV1(int[] arr) {
        int count = 0;
        for(int x : arr){
            if (x==1){
                count++;
            }else{
                count = 0;
            }
        }
        return count;
    }


    //    You’re mixing two pointers (i, j) for a problem that only needs one pointer + streak tracking.
    private static int calculateMaxOne(int[] arr) {
        int i = 0;
        int j = 0;
        int len = arr.length;
        int count = 0;
        while (j < len ){
            if (arr[i] == 0 && arr[j] == 0){
                i++;
                j++;
            } else if (arr[i]==1 && arr[j]==1) {
                // move j to next to check if next element is one
                j++;
                count++;
            } else if (arr[j]==0) {
                i++;
                count = 0;
            }
        }
        System.out.println(count);
        return count;
    }
}
