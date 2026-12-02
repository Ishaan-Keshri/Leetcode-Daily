class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int p=ruleKey.equals("type")?0:ruleKey.equals("color")?1:2;
        int c=0;
        for(int i=0;i<items.size();i++)
        {
            if(items.get(i).get(p).equals(ruleValue))
            {
                c++;
            }
        }
        return c;
    }
}