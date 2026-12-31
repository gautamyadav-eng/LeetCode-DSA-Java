class Solution {

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        ArrayList<Integer>[] graph = new ArrayList[n];

        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }

        for(List<Integer> edge : connections){
            int u = edge.get(0);
            int v = edge.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }
        int dt[] = new int[n];
        int low[] = new int[n];

        int time =0;
        boolean vis[] = new boolean[n];
     List<List<Integer>> ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(!vis[i]){
                dfs(graph,i, vis,dt, low, time, -1, ans);
            }
        }
        return ans;
    }
    public static void dfs(ArrayList<Integer>[] graph, int curr, boolean[] vis,int[] dt,int[] low,int time, int par, List<List<Integer>> ans ){
        vis[curr] = true;
        dt[curr] = low[curr] = ++time;

        for(int i=0; i<graph[curr].size(); i++){
            int nigh = graph[curr].get(i);
            if(nigh == par){
                continue;
            }else if(!vis[nigh]){
                dfs(graph,nigh,vis, dt, low, time, curr, ans);
                low[curr] = Math.min(low[curr], low[nigh]);
                if(dt[curr] < low[nigh]){
                   ans.add(Arrays.asList(curr, nigh));
                }
            }else{
                low[curr] = Math.min(low[curr], dt[nigh]);
            }
        }
     
    }
}