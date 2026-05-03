public class MaximumConsecutiveOne_03 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 1, 1};
//        System.out.println("max conc 1's are  : "+ calculateMaxOneV1(arr));

        System.out.println(checkUsingPointer(arr));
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

}
