import java.util.HashSet;
import java.util.Set;

public class LongestSubstring_06 {
    public static void main(String[] args) {
        String input = "abcabcbbabccca";
        findLongestSubstring(input);

    }

    private static int findLongestSubstring(String input) {
        if (input.isEmpty() || input.length() == 1) {
            return input.length();
        }

        int res = 0;
        boolean[] vis = new boolean[26];

        //left , right pointer
        int left = 0;
        int  right = 0;
        while (right < input.length()){
            while (vis[input.charAt(right) - 'a'] == true){
                vis[input.charAt(left) - 'a']=false;
                left++;
            }

            vis[input.charAt(right) - 'a'] = true;

            res = Math.max(res, (right + left + 1));
            right++;
        }

        return -1;
    }
}
