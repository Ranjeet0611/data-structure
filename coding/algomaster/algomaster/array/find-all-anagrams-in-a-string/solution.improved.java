class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;
        
        int[] pCount = new int[26];
        int[] sCount = new int[26];
        
        for (int i = 0; i < p.length(); i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }
        
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (pCount[i] == sCount[i]) {
                matches++;
            }
        }
        
        int pLen = p.length();
        for (int i = 0; i <= s.length() - pLen; i++) {
            if (matches == 26) {
                result.add(i);
            }
            
            if (i + pLen < s.length()) {
                int leftChar = s.charAt(i) - 'a';
                int rightChar = s.charAt(i + pLen) - 'a';
                
                sCount[leftChar]--;
                if (sCount[leftChar] == pCount[leftChar]) {
                    matches++;
                } else if (sCount[leftChar] == pCount[leftChar] - 1) {
                    matches--;
                }
                
                sCount[rightChar]++;
                if (sCount[rightChar] == pCount[rightChar]) {
                    matches++;
                } else if (sCount[rightChar] == pCount[rightChar] + 1) {
                    matches--;
                }
            }
        }
        return result;
    }
}