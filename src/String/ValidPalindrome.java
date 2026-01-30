package String;

public class ValidPalindrome {
    public static void main(String[] arg){
        String input = "A man, a plan, a canal: Panama";
        System.out.print(isPalindrome(input));
    }

    public static boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]+","").toLowerCase();

        int len = s.length();
        for (int i=0,j=len-1;i<len/2;i++,j--){
            if(s.charAt(i) != s.charAt(j))
                return false;
        }
        return true;
    }
}
