class Solution {
    List<Integer> arr = new ArrayList<>();
    public void solve(int[] nums,int index,List<List<Integer>> result){
        if(index==nums.length){
            result.add(new ArrayList<>(arr));
            return;
        }
        arr.add(nums[index]);
        solve(nums,index+1,result);
        arr.removeLast();
        solve(nums,index+1,result);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(nums,0,result);
        return result;
    }
}