class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        int up[]=new int[n];
        while(k--!=0)
        {
            for(int i=0;i<n;i++)
            {
                up[i] = nums[i];
                if(i>0 && nums[i] > nums[i - 1])
                {
                    up[i]++;
                }
                if(i < n - 1 && nums[i] <= nums[i + 1])
                {
                    up[i]--;
                }  
            }
            nums=Arrays.copyOf(up,n);
        }
        return nums;
    }
}