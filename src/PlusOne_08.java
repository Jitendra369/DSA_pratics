public class PlusOne_08 {
    public static void main(String[] args) {
//        int[] num = {1, 2, 9};
//        int[] num = {1, 9, 9};
        int[] num = {9, 9, 9};
        plusOneToDigit(num);
        ArrayUtils.print(num);
    }

    private static void plusOneToDigit(int[] num) {
        if (num.length == 0) {
            return;
        }

        int carry = 1;
        int len = num.length;

        for (int i = len - 1; i > 0; i--) {
            num[i] = num[i] + carry;
            if (num[i] > 9) {
                carry = num[i] / 10;
                num[i] = num[i] % 10;
            }
        }
        num[0] = num[0] + carry;
    }
}
