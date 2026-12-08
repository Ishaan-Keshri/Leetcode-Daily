class Solution {
    public int matrixSum(int[][] nums) {
        for(int  i=0;i<nums.length;i++)
        {
            Arrays.sort(nums[i]);
        }
        int ans=0;
        for(int i=0;i<nums[0].length;i++)
        {
            int max=-1;
            for(int j=0;j<nums.length;j++)
            {
                max=Math.max(nums[j][i],max);
            }
            ans+=max;
        }
        return ans;
    }
}