class Solution {
    public boolean validPalindrome(String s) {
        String str = s.replaceAll("[^A-Za-z0-9]", "");
        int left=0,right=str.length()-1;
        if(isPalindrome(str, left, right)) {
            return true;
        }
        while(left<right) {
            if(str.charAt(left)!=str.charAt(right)) {
                return isPalindrome(str, left+1, right) || isPalindrome(str, left, right-1);
            } 
            left++;
            right--;
        }
        return true;
    }

    public boolean isPalindrome(String s, int left, int right) {
        while(left<right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}