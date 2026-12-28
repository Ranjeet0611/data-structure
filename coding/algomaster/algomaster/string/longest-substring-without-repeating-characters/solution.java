class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> hmap = new HashMap<>();
        int maxLength = 0;
        int i=0,j=0;
        while(j<s.length()){
            if(hmap.containsKey(s.charAt(j))){
                while(i<hmap.get(s.charAt(j))){
                    hmap.remove(s.charAt(i));
                    i++;
                }
                i = hmap.get(s.charAt(j)) +1;
            }
            hmap.put(s.charAt(j),j);
            maxLength = Math.max(maxLength,j-i+1);
            j++;
        }
        return maxLength;
    }
}