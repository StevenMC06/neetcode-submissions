class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>(); 
        boolean[] visited = new boolean[numCourses];
        boolean[] done = new boolean[numCourses];

        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] prereq: prerequisites){
            graph.get(prereq[0]).add(prereq[1]);
        }

        List<Integer> output = new ArrayList<>();

        for(int course = 0; course < numCourses; course++){
            if(!visited[course]){
                if(hasCycle(course, graph, visited, done, output)){
                    return new int[0];
                }
            }
        }

        int[] result = new int[output.size()];

        for (int i = 0; i < output.size(); i++) {
            result[i] = output.get(i);
        }

        return result;
    }

    private boolean hasCycle(int course, List<List<Integer>> graph, boolean[] visited, boolean[] done, List<Integer> output){
        visited[course] = true;

        for(int neighbor: graph.get(course)){
            if(visited[neighbor] && !done[neighbor]){
                return true;
            }

            if(!visited[neighbor]){
                if(hasCycle(neighbor, graph, visited, done, output)){
                    return true;
                }
            }

        }

        done[course] = true;
        output.add(course);
        return false;
    }
}
