class Pair{
    public int key;
    public int freq;
    public Pair(int key,int freq){
        this.key = key;
        this.freq = freq;
    }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freqMap = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->b.freq-a.freq);
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);
        }
        freqMap.forEach((key,value)->{
            pq.add(new Pair(key,value));
        });
        int [] result = new int[k];
        int i=0;
        while(!pq.isEmpty() && i!=k){
            result[i] = pq.poll().key;
            i++;
        }
        return result;
    }
}