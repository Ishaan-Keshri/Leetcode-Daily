class Solution {
    public String getHint(String secret, String guess) {
        StringBuilder s=new StringBuilder(secret);
        StringBuilder g=new StringBuilder(guess);
        int b=0;
        for(int i=0;i<secret.length();i++)
        {
            if(s.charAt(i)==g.charAt(i))
            {
                b++;
                s.setCharAt(i, '*');
                g.setCharAt(i, '*');
            }
        }
        int c=0;
        for(int i=0;i<secret.length();i++)
        {
            if(s.charAt(i)!='*' && g.indexOf(String.valueOf(s.charAt(i)))!=-1)
            {
                c++;
                
                g.setCharAt(g.indexOf(String.valueOf(s.charAt(i))), '*');
            }
        }
        return b+"A"+c+"B";
    }
}