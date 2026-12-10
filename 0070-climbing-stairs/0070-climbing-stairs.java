// class Solution {
//     public int climbStairs(int n) {
// 		if (n <= 2)
// 			return n;
// 		return  climbStairs(n-1) + climbStairs(n-2);
// 	}
// 	public int countWays(int s)
// 	{
// 		return climbStairs(s);
// 	}
// }

class Solution {
    // public int climbStairs(int n) {
    //     int[] dp = new int[n + 1];
    //     Arrays.fill(dp, -1);
    //     return solve(n, dp);
    // }

    // public int solve(int n, int[] dp) {
    //     if (n <= 1)
    //         return 1;
    //     if (dp[n] != -1)
    //         return dp[n];
    //     dp[n] = solve(n - 1, dp) + solve(n - 2, dp);
    //     return dp[n];
    // }
    //top-down


    public int climbStairs(int n) {
        if(n<=1) return 1;
        int[] dp = new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i =2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    //bottom -up
}
