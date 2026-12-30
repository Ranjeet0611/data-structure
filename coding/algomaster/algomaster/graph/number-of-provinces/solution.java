class Solution {
     public void dfs(List<List<Integer>> adj,int u,boolean visited[]){
        visited[u] = true;
        for(int v:adj.get(u)){
            if(!visited[v]){
                dfs(adj,v,visited);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[isConnected.length];
        int provinces = 0;
        for(int i=0;i<isConnected.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[0].length;j++){
                if(isConnected[i][j]==1){
                    adj.get(i).add(j);
                }
            }
        }
        for(int i=0;i<isConnected.length;i++){
            if(!visited[i]){
                dfs(adj,i,visited);
                provinces++;
            }
        }
        return provinces;
    }
}