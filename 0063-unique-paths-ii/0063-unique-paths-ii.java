class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] dp = new int[obstacleGrid.length][obstacleGrid[0].length];
        for(int[] line:dp){
            Arrays.fill(line,-1);
        }
        return countpaths(0,0,obstacleGrid ,dp);
    }
    public static int countpaths(int row, int col ,int[][] grid, int[][] dp){
        if(row>=dp.length||col>=dp[0].length) return 0;
        if(grid[row][col]==1) return 0;
        if(row==dp.length-1&& col==dp[0].length-1) return 1;
        if(dp[row][col]!=-1) return dp[row][col];

        int down = countpaths(row+1,col,grid,dp);
        int right = countpaths(row,col+1,grid,dp);
        dp[row][col]=down+right;
        return dp[row][col];
    }
}



// class Solution {
//     public int uniquePaths(int m, int n) {
//         int[][] memo = new int[m][n];
//         return countpaths(0, 0, memo);
//     }

//     public static int countpaths(int row, int col, int[][] memo) {
//         if (row >= memo.length || col >= memo[0].length)
//             return 0;
//         if (row == memo.length - 1 && col == memo[0].length - 1)
//             return 1;

//         if (memo[row][col]!=0) return memo[row][col];
//         int down = countpaths(row + 1, col, memo);
//         int right = countpaths(row, col + 1, memo);
//         memo[row][col] = right + down;
//         return memo[row][col];

//     }
// }