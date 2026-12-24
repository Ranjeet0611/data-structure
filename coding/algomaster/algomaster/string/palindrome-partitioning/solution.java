class Solution {
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public void solve(String s,List<List<String>> result,List<String> currentList,int index){
        if(index>=s.length()){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i=index;i<s.length();i++){
            if(!isPalindrome(s,index,i)){
                continue;
            }
            currentList.add(s.substring(index,i+1));
            solve(s,result,currentList,i+1);
            currentList.remove(currentList.size()-1);
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> currentList = new ArrayList<>();
        solve(s,result,currentList,0);
        return result;
    }
}