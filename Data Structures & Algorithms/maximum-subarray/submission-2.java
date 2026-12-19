public class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum = nums[0];
        int currsum=0;
        for (int i : nums){
           if(currsum < 0) currsum = 0;
           currsum += i;
           maxsum = Math.max(maxsum,currsum);
        }
        return maxsum;
    }
}