class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int a=numAdults;
        int c=numChildren;
        return Math.min(c / 8, (a + c) / 12) * 5;
    }
}