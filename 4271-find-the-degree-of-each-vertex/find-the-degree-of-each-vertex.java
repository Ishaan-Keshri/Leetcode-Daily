class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n=matrix.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++)
        {
            int s=0;
            for(int j=0;j<n;j++){
                s+=matrix[j][i];
            }
            ans[i]=s;
        }
        return ans;
    }
}