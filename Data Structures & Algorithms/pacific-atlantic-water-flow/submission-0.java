class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] atlantic = new boolean[rows][cols];
        boolean[][] pacific = new boolean[rows][cols];

        for(int r = 0; r < rows; r++){
            dfs(heights, pacific, r, 0);
            dfs(heights, atlantic, r, cols - 1);
        }

        for(int c = 0; c < cols; c++){
            dfs(heights, pacific, 0, c);
            dfs(heights, atlantic, rows - 1, c);
        }

        List<List<Integer>> res = new ArrayList<>();

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                if(pacific[r][c] && atlantic[r][c]) res.add(List.of(r, c));
            }
        }

        return res;
        
    }

    public void dfs(int[][] heights, boolean[][] reached, int r, int c){

        reached[r][c] = true;
        int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for(int[] d: dir){
            int newR = r + d[0];
            int newC = c + d[1];

            if(Math.min(newR, newC) < 0 || newR >= heights.length || newC >= heights[0].length || reached[newR][newC] || heights[newR][newC] < heights[r][c]) continue;

          
            dfs(heights, reached, newR, newC);
        }

    }
}
