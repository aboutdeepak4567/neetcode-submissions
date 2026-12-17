class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int res = Integer.MAX_VALUE;
        for(int i = 0;i<nums.length;i++){
            int  curSum = 0;int j = i;
            while(j < nums.length){
                curSum += nums[j];
                if(curSum >= target){
                    res = Math.min(res,j-i+1);
                    break;
                }
                j++;
            }
        }
        // if(res == Integer.MAX_VALUE){
        //     return 0;
        // }
        // return res;
        return res == Integer.MAX_VALUE ? 0:res;
        
    }
}