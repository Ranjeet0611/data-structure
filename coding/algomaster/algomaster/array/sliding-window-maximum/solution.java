class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int i=0,j=0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);
        int[] result = new int[nums.length-k+1];
        int resultIndex = 0;
        while(j<nums.length){
            while(j-i+1>k){
                pq.remove(nums[i]);
                i++;
            }
            pq.add(nums[j]);
            if(j-i+1==k){
                result[resultIndex++] = pq.peek();
            }
            j++;
        }
        return result;
    }
}