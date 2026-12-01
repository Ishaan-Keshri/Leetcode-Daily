class Solution {
    public String decodeMessage(String key, String message) {
        HashMap<Character,Character> map=new HashMap<>();
        char arr[]=new char[26];
        int c=0;
        for(int i=0;i<key.length();i++)
        {
            char ch=key.charAt(i);
            if(ch==' ')
            {
                continue;
            }
            if(!map.containsKey(ch))
            {
                map.put(ch,(char)(c+'a'));
                c++;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<message.length();i++)
        {
            char ch=message.charAt(i);
            if(ch!=' ')
            {
                sb.append(map.get(ch));
            }
            else{
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}