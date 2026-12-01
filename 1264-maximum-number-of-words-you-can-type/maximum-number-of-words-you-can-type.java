class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        ArrayList<Character> list=new ArrayList<>();
        for(int i=0;i<brokenLetters.length();i++)
        {
            list.add(brokenLetters.charAt(i));
        }
        String[] arr=text.split(" ");
        int c=0;
        for(String s:arr )
        {
            boolean f=true;
            for(char ch:list)
            {
                if(s.indexOf(ch)!=-1)
                {
                    f=false;
                    break;
                }
            }
            if(f)
            {
                c++;
            }
        }
        return c;
    }

}