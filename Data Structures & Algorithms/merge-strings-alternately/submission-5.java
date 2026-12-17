class Solution {
    public String mergeAlternately(String word1, String word2) {
        int x=0,y=0;
        String str="";
        while(x<word1.length() && y<word2.length()) {
            str += word1.charAt(x);
            str += word2.charAt(y);
            x++;
            y++;
        }
        if(word1.length()<word2.length()){
            str += word2.substring(y);
        }
        if(word1.length()>word2.length()){
            str += word1.substring(x);
        }
        return str;
    }
}