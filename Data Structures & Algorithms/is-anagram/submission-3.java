class Solution {
    public boolean isAnagram(String s, String t) {
        // Map<Character, Integer> map1 = new HashMap<>();
        // Map<Character, Integer> map2 = new HashMap<>();
        // if(s.length() != t.length()) {
        //     return false;
        // }
        // for(int i = 0; i<s.length(); i++) {
        //     if(map1.containsKey(s.charAt(i))) {
        //         map1.put(s.charAt(i), map1.get(s.charAt(i))+1);
        //     } else {
        //         map1.put(s.charAt(i), 1);
        //     }
        // }

        // for(int i = 0; i<t.length(); i++) {
        //     if(map2.containsKey(t.charAt(i))) {
        //         map2.put(t.charAt(i), map2.get(t.charAt(i))+1);
        //     } else {
        //         map2.put(t.charAt(i), 1);
        //     }
        // }

        // return map1.equals(map2);
        int freq1[] = new int[26];
        int freq2[] = new int[26];

        for(int i=0;i<s.length();i++) {
            freq1['z'-s.charAt(i)]++;
        }

        for(int i=0;i<t.length();i++) {
            freq2['z'-t.charAt(i)]++;
        }

        for(int i=0;i<26;i++) {
            if(freq1[i]!=freq2[i]) {
                return false;
            }
        }
        
        return true;
    }
}
