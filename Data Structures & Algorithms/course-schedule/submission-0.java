class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pre: prerequisites){
            graph.get(pre[0]).add(pre[1]);
        }

        int[] state = new int[numCourses];

        for(int course = 0; course < numCourses; course++){
            if(hasCycles(graph, state, course)) return false;
        }

        return true;
    }

    public boolean hasCycles(List<List<Integer>> graph, int[] state, int course){
        if(state[course] == 1) return true;
        if(state[course] == 2) return false;

        state[course] = 1;

        for(int next: graph.get(course)){
            if(hasCycles(graph, state, next)) return true;
        }

        state[course] = 2;

        return false;
    }
}
