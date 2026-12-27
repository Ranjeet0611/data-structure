class Solution {
    public boolean allZeros(int[] freq){
        for(int i=0;i<freq.length;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        int[] freq = new int[26];
        for(int i=0;i<s1.length();i++){
            freq[s1.charAt(i)-'a']++;
        }
        int i=0,j=0;
        while(j<s2.length()){
            freq[s2.charAt(j)-'a']--;
            if(j-i+1>=s1.length()){
                if(allZeros(freq)){
                    return true;
                }
                freq[s2.charAt(i)-'a']++;
                i++;
            }
            j++;
        }
        return false;
    }
}