import java.util.HashSet;
import java.util.Set;

public class LongestSubstring_06 {
    public static void main(String[] args) {
        String input = "geeksforgeeks";
        int longestSubstring = findLongestSubstringUsingMap(input);
        System.out.println("longest substring length "+ longestSubstring);

    }

    private static int findLongestSubstringUsingMap(String input){
        Set<Character> set = new HashSet<>();
        int start = 0;
        int end = 0;
        int max = 0;

        while (end < input.length()){
            if (!set.contains(input.charAt(end))){
                set.add(input.charAt(end));
                max = Math.max(max, end - start + 1);
                end++;
            }else{
                set.remove(input.charAt(end));
                start++;
            }
        }
        return max;
    }

    private static int findLongestSubstring(String input) {
        if (input.isEmpty() || input.length() == 1) {
            return input.length();
        }

        int res = 0; // store max length so far
//        vis[c] → tells if character c is already in the current window
        boolean[] vis = new boolean[256];
        int start = 0;
        int end = 0;

        while (end < input.length()) { // We expand the window by moving right
            while (vis[input.charAt(end)]) {
                vis[input.charAt(start)] = false;
                start++;
            }
            vis[input.charAt(end)] = true;
            res = Math.max(res, end - start + 1);
            end++;
        }
        return res;
    }
}
