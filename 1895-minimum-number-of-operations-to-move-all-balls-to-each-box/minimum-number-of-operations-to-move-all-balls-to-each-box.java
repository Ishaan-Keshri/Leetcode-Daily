class Solution {
    public int[] minOperations(String boxes) {
        char arr[]=boxes.toCharArray();
        int n=arr.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++)
        {
            int min=0;
            for(int j=0;j<n;j++)
            {
                if(i!=j && arr[j]=='1')
                {
                    min+=Math.abs(i-j);
                }
            }
            ans[i]=min;
        }
        return ans;
    }
}