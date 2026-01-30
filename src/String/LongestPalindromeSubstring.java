package String;

public class LongestPalindromeSubstring {
    static int lo =0;
    static int maxLen =0;

    public static void main(String[] arg){
        String input = "cbbd";
        System.out.print(longestPalindrome(input));
    }

    public static String longestPalindrome(String s) {
        char[] input = s.toCharArray();
        if(s.length()<=2)
            return s;

        for (int i=0;i<input.length;i++){
            expandOutside(input,i,i);
            expandOutside(input,i,i+1);
        }
        return s.substring(lo,lo+maxLen);
    }

    public static void expandOutside(char[] s, int left, int right){

        while (left>=0 && right < s.length && s[left] == s[right]) {
            left--;
            right++;
        }
        if(maxLen<right-left-1){
            maxLen = right -left-1;
            lo=left+1;
        }
    }
}
