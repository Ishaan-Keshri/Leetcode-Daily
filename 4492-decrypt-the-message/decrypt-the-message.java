class Solution {
    public String decryptMessage(String s) {
        String arr[]=s.split(" ");
        StringBuilder sb=new StringBuilder();
        for(String m:arr)
        {
            int p=m.indexOf("#");
            int d=Integer.parseInt(m.substring(p+1,m.length()));
            for(int i=0;i<p;i++)
            {
                char ch= m.charAt(i);
                // new position=(old position−key+26)mod26
                sb.append((char)('a' + (ch - 'a' - (d % 26) + 26) % 26));
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}