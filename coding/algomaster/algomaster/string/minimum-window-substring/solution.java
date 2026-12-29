class Solution {
    public String minWindow(String s, String t) {
         Map<Character,Integer> tMap = new HashMap<>();
        int start = -1;
        int minWindow = Integer.MAX_VALUE;
        for(int i=0;i<t.length();i++){
            tMap.put(t.charAt(i),tMap.getOrDefault(t.charAt(i),0)+1);
        }
        int countRequired = t.length();
        int i=0,j=0;
        while(j<s.length()){
            if(tMap.containsKey(s.charAt(j)) && tMap.get(s.charAt(j))>0){
                countRequired--;
            }
            tMap.put(s.charAt(j),tMap.getOrDefault(s.charAt(j),0)-1);
            while(countRequired==0){
                int currentWindow = j-i+1;
                if(minWindow>currentWindow){
                    minWindow = currentWindow;
                    start = i;
                }
                tMap.put(s.charAt(i),tMap.getOrDefault(s.charAt(i),0)+1);
                if(tMap.get(s.charAt(i))>0) {
                    countRequired++;
                }
                i++;
            }
            j++;
        }
        return start == -1 ? "" : s.substring(start, start + minWindow);
    }
}