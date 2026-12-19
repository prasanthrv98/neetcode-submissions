class Solution {

    public static int[][ ] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;

        for(int r = 0; r < rows; r++){
            dfs(board, r, 0);
            dfs(board, r, cols - 1);
        }

        for(int c = 0; c < cols; c++){
            dfs(board, 0, c);
            dfs(board, rows - 1, c);
        }

        for(int r = 0; r < board.length; r++){
            for(int c = 0; c < board[0].length; c++){
                if(board[r][c] == 'S') board[r][c] = 'O';
                else if(board[r][c] == 'O') board[r][c] = 'X';
             }
        }

    
    }

    public void dfs(char[][] board, int r, int c){

        if(Math.min(r, c) < 0 || r >= board.length || c >= board[0].length || 
        board[r][c] != 'O') return;

           board[r][c] = 'S';

        for(int[] d: dir){
            int newR = r + d[0];
            int newC = c + d[1];
            
            dfs(board, newR, newC);
        }
      
    }
}
