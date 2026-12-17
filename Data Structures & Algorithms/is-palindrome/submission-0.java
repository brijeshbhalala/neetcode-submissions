class Solution {
    public boolean isPalindrome(String s) {
        String x = s.replaceAll("[^A-Za-z0-9]", "");
        x=x.toLowerCase();
        int left=0,right=x.length()-1;
        while(left<right) {
            if(x.charAt(left)!=x.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
