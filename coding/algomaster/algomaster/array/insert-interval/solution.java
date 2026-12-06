class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        List<int[]> newIntervals = new ArrayList<>(Arrays.asList(intervals));
        newIntervals.add(newInterval);
        newIntervals.sort((a, b) -> {
            int startComparison = Integer.compare(a[0], b[0]);
            return startComparison != 0 ? startComparison : Integer.compare(a[1], b[1]);
        });
        int[] currentInterval = newIntervals.get(0);
        result.add(currentInterval);
        for(int[] interval:newIntervals){
            if(interval[0]<=currentInterval[1]){
                currentInterval[1] = Math.max(currentInterval[1],interval[1]);
            }
            else{
                currentInterval = interval;
                result.add(currentInterval);
            }
        }
        return result.toArray(new int[0][]);
    }
}