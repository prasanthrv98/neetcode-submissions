class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            boolean[] visited = new boolean[n + 1];

            int u = edge[0], v = edge[1];

            if(connected(graph, visited, u, v)) return new int[] {u, v};

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return new int[0];
    }

    public boolean connected(List<List<Integer>> graph, boolean[] visited, int current, int target){
        if(graph.get(current) == graph.get(target)) return true;

        visited[current] = true;

        for(int next: graph.get(current)){
            if(visited[next]) continue;
            if(connected(graph, visited, next, target)) return true;
        }

        return false;
    }
}
