class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int currBest = Integer.MAX_VALUE;
        int currSum = 0;

        int l = 0;
        for(int r =0; r<nums.length; r++) {
            currSum+= nums[r];
            while(currSum >= target) {
                currBest = Math.min(r-l + 1, currBest);
                currSum-= nums[l];
                l++;
            }
        }

        return currBest == Integer.MAX_VALUE? 0: currBest;
    }
}