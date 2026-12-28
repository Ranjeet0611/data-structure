class Solution {
    public void solve(List<String> result,StringBuilder sb,int open,int close,int n){
        if(open==n && close==n){
            result.add(sb.toString());
            return;
        }
        if(open<n){
            sb.append('(');
            solve(result,sb,open+1,close,n);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            solve(result,sb,open,close+1,n);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        solve(result,sb,0,0,n);
        return result;
    }
}