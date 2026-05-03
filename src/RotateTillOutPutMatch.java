public class RotateTillOutPutMatch {
    public static void main(String[] args) {
        String input = "abcde";
        String output = "eabcd";
        boolean isRotationAvailable = isRotationAvaliableV2(input, output);
        System.out.println("rotaion is "+ isRotationAvailable);
    }

    private static boolean isRotationAvaliable(String input, String output) {
        if (input.length() != output.length()){
            return false;
        }

        String combine = input + output;
        return combine.contains(output);
    }

    // brute force
    private static boolean isRotationAvaliableV2(String input, String output) {
        if (input.length() != output.length()){
            return false;
        }
        for (int i =0; i< input.length();i++){
            input = input.substring(1)+ input.charAt(0);
            if (input.equals(output)) return true;
        }
        return false;
    }

}
