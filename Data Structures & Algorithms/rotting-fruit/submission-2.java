class Solution {
    public int orangesRotting(int[][] grid) {
        Deque<int[]> queue = new ArrayDeque<>();
        int fresh = 0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                if(grid[r][c] == 2) queue.offer(new int[] {r, c});
                else if(grid[r][c] == 1) fresh++;
            }
        }

        int min = 0;
        int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while(!queue.isEmpty() && fresh > 0){
            int size = queue.size();

            for(int i = 0; i < size; i++){
                int[] cell = queue.poll();

                for(int[] d: dir){
                    int newR = cell[0] + d[0];
                    int newC = cell[1] + d[1];

                    if(Math.min(newR, newC) < 0 || newR >= grid.length || newC >= grid[0].length || grid[newR][newC] != 1) continue;

                    // if(grid[newR][newC] == 1){
                        grid[newR][newC] = 2;
                    queue.offer(new int[] {newR, newC});
                        fresh--;
                    // }
                }
            }

            min++;
        }
        return fresh == 0 ? min : -1;
    }
}
