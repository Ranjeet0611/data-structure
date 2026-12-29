class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        int[] map = new int[128];
        for (char c : t.toCharArray()) {
            map[c]++;
        }
        int countRequired = t.length();
        int start = 0, minLen = Integer.MAX_VALUE;
        int i = 0, j = 0;
        
        while (j < s.length()) {
            char c1 = s.charAt(j);
            if (map[c1] > 0) {
                countRequired--;
            }
            map[c1]--;
            j++;
            
            while (countRequired == 0) {
                if (j - i < minLen) {
                    minLen = j - i;
                    start = i;
                }
                char c2 = s.charAt(i);
                map[c2]++;
                if (map[c2] > 0) {
                    countRequired++;
                }
                i++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}