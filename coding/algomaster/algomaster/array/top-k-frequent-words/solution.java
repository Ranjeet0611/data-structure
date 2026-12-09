class Pair{
    public String key;
    public int freq;
    public Pair(String key,int freq){
        this.key = key;
        this.freq = freq;
    }
}
class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String,Integer> freqMap = new HashMap<>();
        List<String> result = new ArrayList<>();
        for(String word:words){
            freqMap.put(word,freqMap.getOrDefault(word,0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(b.freq==a.freq){
                return a.key.compareTo(b.key);
            }
            return b.freq-a.freq;
        });
        freqMap.forEach((key,value)->{
            pq.add(new Pair(key,value));
        });
        for(int i=0;i<k;i++){
            result.add(Objects.requireNonNull(pq.poll()).key);
        }
        return result;
    }
}