class Solution {
    public int minDeletion(String s, int k) {
        int f[]=new int[26];
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++)
        {
            f[s.charAt(i)-'a']++;
            set.add(s.charAt(i));
        }
        int d=set.size()-k;
        if(d<=0)
        {
            return 0;
        }
        int c=0;
        Arrays.sort(f);
        for(int i=0;i<26;i++)
        {
            if(f[i]!=0)
            {
                if(d!=0)
                {
                    c+=f[i];
                    d--;
                }
                else{
                    break;
                }
            }
        }
        return c;
    }
}