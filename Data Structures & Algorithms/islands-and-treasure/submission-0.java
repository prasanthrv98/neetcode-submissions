class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int INF = Integer.MAX_VALUE;
        Queue<int[]> queue = new ArrayDeque<>();

        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] == 0) queue.offer(new int[] {row, col});
            }
        }

        int[][] dir = {{1,0}, {-1, 0}, {0, 1}, {0, -1}};

        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i = 0; i < size; i++){
                int[] cell = queue.poll();

                for(int[] d: dir){
                    int newR = cell[0] + d[0];
                    int newC = cell[1] + d[1];

                    if(Math.min(newR, newC) < 0 || newR >= grid.length || newC >= grid[0].length || grid[newR][newC] != INF) continue;

                    if(grid[newR][newC] == INF) grid[newR][newC] = grid[cell[0]][cell[1]] +  1;

                    queue.offer(new int[]{ newR, newC});

                }
            }
        }

       
    }
}
