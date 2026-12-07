class Solution {
    public String reverseWords(String s) {
        String[] arr=s.split(" ");
        int c=vowel(arr[0]);
        StringBuilder sb=new StringBuilder(arr[0]);
        for(int i=1;i<arr.length;i++)
        {
            if(vowel(arr[i])==c)
            {
                sb.append(" "+rev(arr[i]));
            }
            else{
                sb.append(" "+arr[i]);
            }
        }
        return sb.toString();
    }
    private int vowel(String m)
    {
        int c=0;
        for(int i=0;i<m.length();i++)
        {
            char ch=m.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
            {
                c++;
            }
        }
        return c;
    }
    private String rev(String m)
    {
        StringBuilder sb=new StringBuilder(m);
        return sb.reverse().toString();
    }
}