class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        boolean[] visited = new boolean[numCourses];
        boolean[] done = new boolean[numCourses];

        for(int i= 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] prereq: prerequisites){
            graph.get(prereq[0]).add(prereq[1]);
        }

        for(int course = 0; course< numCourses; course++){
            if(!visited[course]){
                if(hasCycle(course, graph, visited, done)){
                    return false;
                }
            }
        }

        return true;
    }

    private boolean hasCycle(int course, List<List<Integer>> graph, boolean[] visited, boolean[] done){
        visited[course] = true;

        for(int neighbor: graph.get(course)){
            if(visited[neighbor] && !done[neighbor]){
                return true;
            }

            if(!visited[neighbor]){
                if(hasCycle(neighbor, graph, visited, done)){
                    return true;
                }
            }
        }

        done[course] = true;
        return false;
    }

}
