class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i =0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pre: prerequisites){
            graph.get(pre[0]).add(pre[1]);
        }

        int[] state = new int[numCourses];
        List<Integer> order = new ArrayList<>();

        for(int course = 0; course < numCourses; course++){
            if(hasCycles(graph, state, order, course)) return new int[] {};
        }

        int [] result = new int[numCourses];
        for(int i = 0; i < result.length; i++){
            result[i] = order.get(i);
        }

        return result;
    }

    public boolean hasCycles(List<List<Integer>> graph, int[] state, List<Integer> order, int course){

        if(state[course] == 1) return true;
        if(state[course] == 2) return false;

        state[course] = 1;

        for(int next: graph.get(course)){
            if(hasCycles(graph, state, order, next)) return true;
        }

        state[course] = 2;
        order.add(course);

        return false;


    }
}
