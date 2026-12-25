class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        HashMap<Integer, Boolean> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        int n = graph.length;
        for(int i=0; i<n; i++){
            if(dfs(i,graph, map)){
                ans.add(i);
            }
        }
        return ans;
    }
    public boolean dfs(int node, int[][] graph, HashMap<Integer, Boolean> map ){
        if(map.containsKey(node)){
            return map.get(node);
        }
        map.put(node, false);
        for(int nighbours: graph[node]){
            if(!dfs(nighbours, graph,map)){
                return false;
            }
        }
        map.put(node, true);
        return true;
    }

}