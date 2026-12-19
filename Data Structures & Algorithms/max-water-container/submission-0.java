class Solution {
    public int maxArea(int[] nums) {
        int l=0;
        int r=nums.length-1;
        int maxArea=0;
        while(l<=r)
        {
            int area=(Math.min(nums[l],nums[r]))*(r-l);
            if(nums[l]<nums[r]) l++;
            else r--;
            maxArea=Math.max(maxArea,area);
        }
        return maxArea;
    }
}
