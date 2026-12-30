class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hash=new HashMap<>();
        int c=0;
        for(String ch:arr)
        {
            hash.put(ch,hash.getOrDefault(ch,0)+1);
        }
        for(String ch:arr)
        {
            if(hash.get(ch)==1)
            {
                c++;
                if(c==k)
                {
                    return ch;
                }
            }
        }
        return "";
    }
}