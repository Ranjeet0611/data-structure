class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int[] result = new int[temperatures.length];
        int n = temperatures.length-1;
        for(int i=n;i>=0;i--){
            while(st.isEmpty()==false && temperatures[i]>=temperatures[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()){
                result[i]=0;
            }
            else{
                result[i] = st.peek()-i;
            }
            st.push(i);
        }
        return result;
    }
}