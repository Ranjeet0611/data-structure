class Solution {
    public void convert(String[][] board,List<List<String>> result){
        List<String> temp = new ArrayList<>();
        for(int i=0;i<board.length;i++){
            StringBuilder sb = new StringBuilder();
            for(int j=0;j<board.length;j++){
                sb.append(board[i][j]);
            }
            temp.add(sb.toString());
        }
        result.add(temp);

    }
    public boolean isSafe(String[][] board,int row,int col,int n){
        // left
        for (int j = col - 1; j >= 0; j--) {
            if (board[row][j].equals("Q")) return false;
        }

        // right
        for (int j = col + 1; j < n; j++) {
            if (board[row][j].equals("Q")) return false;
        }

        // up
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col].equals("Q")) return false;
        }

        // down
        for (int i = row + 1; i < n; i++) {
            if (board[i][col].equals("Q")) return false;
        }

        // upper-left
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j].equals("Q")) return false;
        }

        // upper-right
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j].equals("Q")) return false;
        }

        // lower-left
        for (int i = row + 1, j = col - 1; i < n && j >= 0; i++, j--) {
            if (board[i][j].equals("Q")) return false;
        }

        // lower-right
        for (int i = row + 1, j = col + 1; i < n && j < n; i++, j++) {
            if (board[i][j].equals("Q")) return false;
        }

        return true;
    }
    public void solve(String[][] board,List<List<String>> result,int col,int n){
        if(col==n){
            convert(board,result);
            return;
        }
        for(int row=0;row<n;row++){
            if(isSafe(board,row,col,n)){
                board[row][col] = "Q";
                solve(board,result,col+1,n);
                board[row][col] = ".";
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        String[][] board = new String[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]=".";
            }
        }
        solve(board,result,0,n);
        return result;
    }
}