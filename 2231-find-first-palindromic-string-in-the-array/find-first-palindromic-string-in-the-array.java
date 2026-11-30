class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++)
        {
            if(palin(words[i].toCharArray()))
            {
                return words[i];
            }
        }
        return "";
    }
    private boolean palin(char[] arr)
    {
        int start=0,end=arr.length-1;
        while(start<end)
        {
            if(arr[start]!=arr[end])
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}