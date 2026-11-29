class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int f[]=new int[26];
        for(int i=0;i<allowed.length();i++)
        {
            f[allowed.charAt(i)-'a']++;
        }
        int ans=0;
        for(int i=0;i<words.length;i++)
        {
            boolean flg=true;
            for(int j=0;j<words[i].length();j++)
            {
                if(f[words[i].charAt(j)-'a']==0)
                {
                    flg=false;
                    break;
                }
            }
            if(flg)
            {
                ans++;
            }
        }
        return ans;
    }
}