import java.util.*;
class Assignment_course_schedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int totalCourses = numCourses;
        ArrayList<ArrayList<Integer>> adjacencyList = new ArrayList<>();
        Queue<Integer> courseQueue = new LinkedList<>();
        
        // Initialize adjacency list for the graph
        for(int i = 0; i < totalCourses; i++){
            adjacencyList.add(new ArrayList<>());
        }
        // Build the graph using prerequisites
        for(int[] edge : prerequisites){
            int course = edge[0];
            int prerequisite = edge[1];
            adjacencyList.get(prerequisite).add(course);
        }
        
        int completedCourses = 0;
        int[] inDegrees = new int[totalCourses];
        
        // Calculate in-degrees (number of prerequisites) for each course
        for(int i = 0; i < totalCourses; i++){
            for(int neighbor : adjacencyList.get(i)){
                inDegrees[neighbor]++;
            }
        }
        // Add courses with zero prerequisites to the queue
        for(int i = 0; i < totalCourses; i++){
            if(inDegrees[i] == 0){
                courseQueue.offer(i);
            }
        }
        // Perform topological sort (Kahn's Algorithm)
        while(!courseQueue.isEmpty()){
            int currentCourse = courseQueue.poll();
            completedCourses++;
            for(int neighbor : adjacencyList.get(currentCourse)){
                inDegrees[neighbor]--;
                if(inDegrees[neighbor] == 0){
                    courseQueue.offer(neighbor);
                }
            }
        }
        // If all courses have been processed, no cycle exists
        return completedCourses == totalCourses;
    }
}
//[1,0]

//[1,0]
//[0,1]