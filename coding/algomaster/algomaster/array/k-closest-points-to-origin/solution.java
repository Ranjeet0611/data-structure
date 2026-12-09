class Pair{
    public int value;
    public int[] pairs;
    public Pair(int value,int [] pairs){
        this.value = value;
        this.pairs = pairs;
    }
}
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            return a.value - b.value;
        });
        for(int[] point:points){
            int x = point[0];
            int y = point[1];
            int result = (int) (Math.pow(x, 2) + Math.pow(y, 2));
            pq.add(new Pair(result, point));
        }
        int[][] result = new int[k][2];
        for(int i=0;i<k;i++){
            result[i] = Objects.requireNonNull(pq.poll()).pairs;
        }
        return result;
    }
}