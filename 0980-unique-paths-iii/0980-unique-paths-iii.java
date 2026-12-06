class Solution {
    public int uniquePathsIII(int[][] grid) {
        // int[][] dp = new int[grid.length][grid[0].length];
        // for(int[] line : dp){
        //     Arrays.fill(line,-1);
        // }
        int row = -1, col = -1, remaining = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] != -1)
                    remaining++;
                if (grid[i][j] == 1) {
                    row = i;
                    col = j;
                }
            }
        }
        return countpaths(row, col, grid, remaining);
    }

    public static int countpaths(int row, int col, int[][] grid, int remaining) {
        if (row<0 || row >= grid.length || col<0 || col >= grid[0].length )
            return 0;
        if (grid[row][col] == -1)
            return 0;
        if (grid[row][col] == 2)
            return remaining ==1 ? 1:0;
        int original = grid[row][col];
        grid[row][col]=-1;


        int path = countpaths(row+1,col,grid,remaining-1)
                +  countpaths(row-1,col,grid,remaining-1)
                +  countpaths(row,col+1,grid,remaining-1)
                +  countpaths(row,col-1,grid,remaining-1);      
        grid[row][col]=original;
        return path;
    }
}