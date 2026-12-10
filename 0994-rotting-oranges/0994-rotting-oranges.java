class Solution {
    public int orangesRotting(int[][] grid) {
        int row = grid.length , col = grid[0].length;
        Queue<int[]>  queue = new ArrayDeque<>();
        int fresh =0;
        int min =0;
        int[][]  directions = {{1,0},{0,1},{-1,0},{0,-1}};
        for(int i =0 ;i<row;i++){
            for(int j =0;j<col;j++){
                if(grid[i][j] == 2)queue.offer(new int[]{i,j});
                else if(grid[i][j]==1)fresh++;
            }
        }
        while(!queue.isEmpty()&& fresh >0){
            int levelSize = queue.size();
            for(int i =0 ; i<levelSize;i++){
                int[] cell = queue.poll();
                for(int[] dir:directions){
                    int r = cell[0]+dir[0];
                    int c = cell[1]+dir[1];
                    if(r<0|| r>=row || c<0||c>=col) continue;
                    if(grid[r][c]!=1) continue;
                    grid[r][c]=2;
                    fresh--;
                    queue.offer(new int[]{r,c});
                }
            }
            min++;
        }
        return fresh ==0 ? min:-1;
    }
}