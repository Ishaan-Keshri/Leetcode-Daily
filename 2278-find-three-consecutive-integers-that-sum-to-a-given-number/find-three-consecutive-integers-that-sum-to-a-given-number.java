class Solution {
    public long[] sumOfThree(long num) {
        //(x-1)+x+(x+1)=num
        // 3x=num
        // x=num/3
        if((num/3)*3!=num)
        {
            return new long[0];
        }
        return new long[]{(num/3)-1, num/3, (num/3)+1};
    }
}