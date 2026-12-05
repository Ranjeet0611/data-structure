class Pair{
    public int x;
    public int y;
    public Pair(int x,int y){
        this.x = x;
        this.y = y;
    }
}
class Solution {
    public boolean isValid(int i,int j,int n,int m){
        if(i<0 || i>=n || j<0 || j>=m){
            return false;
        }
        return true;
    }
    public int[][] updateMatrix(int[][] mat) {
         int n = mat.length;
        int m = mat[0].length;
        int x[] = {0,0,1,-1};
        int y[] = {1,-1,0,0};
        int[][] result = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                result[i][j] = -1;
            }
        }
        Queue<Pair> queue = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==0){
                    result[i][j] = 0;
                    queue.add(new Pair(i,j));
                }
            }
        }
        while(!queue.isEmpty()){
            Pair pair = queue.poll();
            for(int i=0;i<4;i++){
                int dx = x[i] + pair.x;
                int dy = y[i] + pair.y;
                if(isValid(dx,dy,n,m) && result[dx][dy]==-1){
                    result[dx][dy] = result[pair.x][pair.y]+1;
                    queue.add(new Pair(dx,dy));
                }
            }
        }
        return result;
    }
}