class Solution {
    private void shuffle(int[] nums) {
        java.util.Random rand = new java.util.Random();
        for (int i = nums.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            swap(nums, i, j);
        }
    }
    public int partition(int[] nums, int left, int right){
        int pivot = nums[right];
        int storeIndex = left;
        for(int i = left; i < right; i++){
            if(nums[i] < pivot){
                swap(nums, storeIndex, i);
                storeIndex++;
            }
        }
        swap(nums, storeIndex, right);
        return storeIndex;
    }
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public int quickSelect(int[] nums, int left, int right, int targetIndex){
        if(left == right){
            return nums[left];
        }
        // Randomize pivot to avoid worst-case O(N^2)
        int pivotIndex = left + new java.util.Random().nextInt(right - left + 1);
        swap(nums, pivotIndex, right);
        
        pivotIndex = partition(nums, left, right);
        if(pivotIndex == targetIndex){
            return nums[pivotIndex];
        }
        if(pivotIndex < targetIndex){
            return quickSelect(nums, pivotIndex + 1, right, targetIndex);
        }
        return quickSelect(nums, left, pivotIndex - 1, targetIndex);
    }
    public int findKthLargest(int[] nums, int k){
        int targetIndex = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, targetIndex);
    }
}