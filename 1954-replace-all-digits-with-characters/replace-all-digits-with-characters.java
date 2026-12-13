class Solution {
    public String replaceDigits(String s) {
        String ns="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(!(ch>='0' && ch<='9'))
            {
                ns=ns+ch;
            }
            else
            {
                ns=ns+(char)(Integer.valueOf(s.charAt(i-1))+(Integer.valueOf(ch)-'0'));
            }
        }
        return ns;
    }
}