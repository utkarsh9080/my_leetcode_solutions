class Solution {
    public int minimumAverageDifference(int[] nums) {
        long  total = 0;
        for(int num :nums){
            total+=num;
        }
        long sum=0;
        long count=Integer.MAX_VALUE;
        int in=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            long left=sum/(i+1);
            long right=0;
            if(i!=nums.length-1){
                right=(total-sum)/(nums.length-i-1);
            }
            long ab = Math.abs(left-right);
            if(ab<count){
                count=ab;
                in=i;
            }
        }
        return in;
    }
}