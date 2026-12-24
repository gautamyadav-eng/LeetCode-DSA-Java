class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        ArrayList<Integer>[] graph = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            boolean vis[] = new boolean[n+1];
            if (hasPath(graph, u, v, vis)) {
                return new int[] { u, v };
            }
            graph[u].add(v);
            graph[v].add(u);

        }
        return new int[0];
    }

    public boolean hasPath(ArrayList<Integer>[] graph, int src, int dest, boolean vis[]) {

        if (src == dest) {
            return true;
        }
        vis[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            int nighbours = graph[src].get(i);
            if (!vis[nighbours]) {
                if (hasPath(graph, nighbours, dest, vis)) {
                    return true;
                }
            }
        }
        return false;
    }
}