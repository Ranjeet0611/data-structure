class Pair{
    int start;
    int end;
    public Pair(int start,int end){
        this.start = start;
        this.end = end;
    }
}
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        List<Pair> listOfIntervals = new ArrayList<>();
        for(int[] interval:intervals){
            listOfIntervals.add(new Pair(interval[0],interval[1]));
        }
        listOfIntervals.sort(new Comparator<Pair>(){
            @Override
            public int compare(Pair o1, Pair o2) {
                if(o1.end<o2.end){
                    return -1;
                }
                else if(o1.end>o2.end){
                    return 1;
                }
                return 0;
            }
        });
        int end = listOfIntervals.get(0).end;
        int result = 0;
        for(int i=1;i<listOfIntervals.size();i++){
            if(listOfIntervals.get(i).start<end){
                result++;
            }
            else{
                end = listOfIntervals.get(i).end;
            }
        }
        return result;
    }
}