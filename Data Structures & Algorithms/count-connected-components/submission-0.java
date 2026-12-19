class Solution {
    public int countComponents(int n, int[][] edges) {

        List<List<Integer>> graph = new ArrayList<>();
        boolean[] visited = new boolean[n];

        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        } 

        int component = 0;
        for(int node = 0; node < n; node++){
            if(!visited[node]){
                component++;
                dfs(graph, visited, node);
            }
        }

        return component;
    }

    public void dfs(List<List<Integer>> graph, boolean[] visited, int node){
        visited[node] = true;

        for(int next: graph.get(node)){
            if(visited[next]) continue;
            dfs(graph, visited, next);
        }
    }
}
