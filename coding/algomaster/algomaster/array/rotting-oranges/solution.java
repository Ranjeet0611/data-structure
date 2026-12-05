class GraphNode {
    public int x;
    public int y;
    public int time;
    public GraphNode(int time,int x,int y){
        this.x = x;
        this.y = y;
        this.time = time;
    }
}
class Solution {
    public boolean isValid(int i,int j,int n,int m){
        if(i<0 || i>=n || j<0 || j>=m){
            return false;
        }
        return true;
    }
    public int orangesRotting(int[][] grid) {
        Queue<GraphNode> queue = new LinkedList<>();
        int x[] = {0, 0, 1, -1};
        int y[] = {1, -1, 0, 0};
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    queue.add(new GraphNode(0,i,j));
                }
            }
        }
        int result = 0;
        while(!queue.isEmpty()){
            GraphNode node = queue.poll();
            int X = node.x;
            int Y = node.y;
            result = node.time;
            for(int i=0;i<4;i++){
                int dx = x[i] + X;
                int dy = y[i] + Y;
                if(isValid(dx,dy,grid.length,grid[0].length) && grid[dx][dy]==1){
                    grid[dx][dy] =2;
                    int time = node.time + 1;
                    queue.add(new GraphNode(time,dx,dy));
                }
            }
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }
        return result;
    }
}