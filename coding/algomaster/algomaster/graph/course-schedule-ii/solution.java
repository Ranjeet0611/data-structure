class Solution {
    public boolean dfs(List<List<Integer>> adj,Stack<Integer> st,int u,int[] state){
        state[u] = 1;
        for (int v : adj.get(u)) {
            if (state[v] == 1) {
                return true;
            }
            if (state[v] == 0) {
                if (dfs(adj, st, v, state)) {
                    return true;
                }
            }
        }
        state[u] = 2;
        st.push(u);
        return false;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        for(int i=0;i<numCourses;i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] course:prerequisites){
            adj.get(course[1]).add(course[0]);
        }
        int[] state = new int[numCourses];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<numCourses;i++){
            if (state[i] == 0) {
                if (dfs(adj, st, i, state)) {
                    return new int[0];
                }
            }
        }
        int[] result = new int[numCourses];
        int index = 0;
        while(!st.isEmpty()){
            result[index++] = st.pop();
        }
        return result;
    }
}