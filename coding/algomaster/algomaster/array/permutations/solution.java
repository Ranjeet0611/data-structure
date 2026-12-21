class Solution {
    public void solve(int nums[],List<List<Integer>> result,List<Integer> arr,boolean[] used){
        if(arr.size()==nums.length){
            result.add(new ArrayList<>(arr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            arr.add(nums[i]);
            used[i] = true;
            solve(nums,result,arr,used);
            arr.remove(arr.size()-1);
            used[i] = false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        solve(nums,result,arr,used);
        return result;
    }
}