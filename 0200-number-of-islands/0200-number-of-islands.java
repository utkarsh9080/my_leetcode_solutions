class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m=grid[0].length;
        boolean[][] visited = new boolean[n][m];
        Queue<int[]> queue = new ArrayDeque<>();
        int islands =0;
        int[][] directions = {{0,1},{1,0},{0,-1},{-1,0}};
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='0'||visited[i][j]) continue;
                islands++;
                visited[i][j]=true;
                queue.offer(new int[]{i,j});
                while(!queue.isEmpty()){
                    int[] cell = queue.poll();
                    for( int[] dir:directions){
                        int row = cell[0]+dir[0];
                        int col = cell[1]+dir[1];
                        if(row<0 || row >=n || col<0 || col >=m ) continue;
                        if(grid[row][col]=='0'||visited[row][col]) continue;
                        visited[row][col]=true;
                        queue.offer(new int[]{row,col});
                    }
                }
            }
        }
        return islands;
    }
}