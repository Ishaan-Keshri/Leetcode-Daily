class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        for(int i:set)
        {
            if(!set.contains(rev(i)))
            {
                return i;
            } 
        }
        return -1;
    }
    private int rev(int n)
    {
        int r=0;
        while(n!=0)
        {
            r=(r*10)+n%10;
            n/=10;
        }
        return r;
    }
}