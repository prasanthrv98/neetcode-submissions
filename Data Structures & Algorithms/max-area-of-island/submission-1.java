class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int res = 0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                if(grid[r][c] == 1){
                   res = Math.max(res, dfs(grid, r, c));
                }
            }
        }

        return res;
    }

    public int dfs(int[][] grid, int r, int c){
        if(Math.min(r, c) < 0 || r == grid.length || c == grid[0].length
        || grid[r][c] == 0) return 0;

        int count = 0;
        grid[r][c] = 0;

        count += dfs(grid, r + 1, c);
        count += dfs(grid, r - 1, c);
        count += dfs(grid, r, c + 1);
        count += dfs(grid, r, c - 1);

     

        int area = 1 + count;

        return area;
    }
}
