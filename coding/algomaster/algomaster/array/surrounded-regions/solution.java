class Solution {
    public void dfs(char[][] board,int i,int j,int n,int m){
        if(i<0 || i>=n || j<0 || j>=m || board[i][j]!='O'){
            return;
        }
        board[i][j]='$';
        dfs(board,i+1,j,n,m);
        dfs(board,i-1,j,n,m);
        dfs(board,i,j-1,n,m);
        dfs(board,i,j+1,n,m);
    }
    public void solve(char[][] board) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(i==0 || i==board.length-1 || j==0 || j==board[0].length-1){
                    if(board[i][j]=='O'){
                        dfs(board,i,j,board.length,board[0].length);
                    }
                } 
              }
            }
            for(int i=0;i<board.length;i++){
                for(int j=0;j<board[0].length;j++){
                    if(board[i][j]=='O'){
                        board[i][j]='X';
                    }
                }
            }
            for(int i=0;i<board.length;i++){
                for(int j=0;j<board[0].length;j++){
                    if(board[i][j]=='$'){
                        board[i][j]='O';
                    }
                }
            }
        }
    }
