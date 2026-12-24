class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //bfs
    //     ArrayList<Integer>[] graph = new ArrayList[numCourses];
    //     int[] indegree = new int[numCourses];
    //     for(int i =0; i<numCourses; i++){
    //         graph[i] = new ArrayList<>();
    //     }
    //     for(int i =0; i<prerequisites.length; i++){
    //         int a = prerequisites[i][0];
    //         int b = prerequisites[i][1];

    //         graph[b].add(a);
    //         indegree[a]++;
    //     }
    //     Queue<Integer> q = new LinkedList<>();
    //    for(int i =0; i<numCourses; i++){
    //     if(indegree[i] == 0){
    //         q.offer(i);
    //     }
    //    }
    //    int count =0;
    //     while(!q.isEmpty()){
    //         int curr = q.poll();
    //         count++;
    //             for(int i=0; i<graph[curr].size(); i++){
    //                 int nighbours = graph[curr].get(i);
    //                 indegree[nighbours]--;
    //                 if(indegree[nighbours] == 0){
    //                     q.offer(nighbours);
    //                 }
    //             }
            
       
    //     }
    //     return count == numCourses;

    //dfs
     ArrayList<Integer>[] graph = new ArrayList[numCourses];
       
         for(int i =0; i<numCourses; i++){
             graph[i] = new ArrayList<>();
         }
         for(int i =0; i<prerequisites.length; i++){
             int a = prerequisites[i][0];
             int b = prerequisites[i][1];
             graph[b].add(a);
             
         }
         
         boolean vis[] = new boolean[numCourses];
         boolean pathVis[] = new boolean[numCourses];
         for(int i =0; i<numCourses; i++){
            if(!vis[i]){
                if(Undirected(graph,vis, pathVis,i)){
                    return false;
                }
            }
         }
         return true;
   

    }
         public boolean Undirected(ArrayList<Integer>[] graph, boolean[] vis,boolean[] pathVis, int curr){
         vis[curr] = true;
         pathVis[curr] = true;
         for(int i=0; i<graph[curr].size();i++){
            int nighbours = graph[curr].get(i);
            if(!vis[nighbours] ){
                if(Undirected(graph,vis, pathVis, nighbours)){
                    return true;
                }
            }else if(pathVis[nighbours]){
                return true;
            }
         }
         pathVis[curr] =false;
         return false;
         }
}