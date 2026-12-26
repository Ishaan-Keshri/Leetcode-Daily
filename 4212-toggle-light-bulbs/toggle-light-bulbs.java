class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] hash=new int[101];
        for(int n: bulbs)
        {
            hash[n]++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<=100;i++)
        {
            if(hash[i]%2==1)
            {
                ans.add(i);
            }
        }
        return ans;
    }
}