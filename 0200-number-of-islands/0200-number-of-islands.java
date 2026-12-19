class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int isLand = 0;
        for(int i =0; i<n; i++){
            for(int j =0; j< m; j++){
                if(grid[i][j] == '1'){
                    isLand++;
                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i,j});
                    grid[i][j] = '0';

                    while(!q.isEmpty()){
                        int curr[] = q.poll();
                        int r = curr[0];
                        int c = curr[1];
                        int nighbours[][] = {{r-1, c},{r+1,c},{r,c-1},{r,c+1}};

                        for(int nighbour[] : nighbours){
                            int nr = nighbour[0];
                            int nc= nighbour[1];

                            if(nr < 0|| nr >= n|| nc<0|| nc>=m || grid[nr][nc] != '1'){
                                continue;
                            }
                            q.offer(new int[]{nr,nc});
                            grid[nr][nc] = 0;
                        }
                    }
                }
            }
        }
        return isLand;
    }
}