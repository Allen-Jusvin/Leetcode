class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int goal=0;
        for(int i=0;i<n-1;i++)
        {
            if(goal>=i)
            {
                goal=Math.max(goal,i+nums[i]);
            }
            else{
                break;
            }
        }
        return goal>=n-1;
    }
}