class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len1 = s1.length();
        int len2 = s2.length();
        if (len1 > len2) return false;
        
        int[] count = new int[26];
        for (int i = 0; i < len1; i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }
        
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] == 0) matches++;
        }
        
        if (matches == 26) return true;
        
        for (int i = len1; i < len2; i++) {
            int right = s2.charAt(i) - 'a';
            int left = s2.charAt(i - len1) - 'a';
            
            if (count[right] == 0) matches--;
            count[right]--;
            if (count[right] == 0) matches++;
            
            if (count[left] == 0) matches--;
            count[left]++;
            if (count[left] == 0) matches++;
            
            if (matches == 26) return true;
        }
        
        +
        return false;
    }
}