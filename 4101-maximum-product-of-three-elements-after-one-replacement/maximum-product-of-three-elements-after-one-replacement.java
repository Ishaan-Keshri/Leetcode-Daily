class Solution {
    public long maxProduct(int[] nums) {
        
        long m1=0;
        long m2=0;
        for(int i=0;i<nums.length;i++)
        {
            long v=Math.abs((long) nums[i]);
            if(v>Math.abs(m1))
            {
                m2=m1;
                m1=nums[i];
            }
            else if(v>Math.abs(m2))
            {
                m2=nums[i];
            }
        }
        
        return Math.max(m1*m2*-100000L,m1*m2*100000L);
    }
}