class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMaxs(nums)-sumSubarrayMins(nums);
    }
   public long sumSubarrayMins(int[] arr) {
        int n=arr.length;
        int nse[]=new int[n];
        int psee[]=new int[n];
        long total=0;
        nse=findNSE(arr);
        psee=findPSEE(arr);
        for(int i=0;i<n;i++)
        {
            int left=i-psee[i];
            int right=nse[i]-i;
            total=total+(right*left*1L*arr[i]);
        }
        return total;
    }
    public int[] findNSE(int[] arr) {
        int n=arr.length;
        int nse[]=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--)
        {
            while(!st.empty() && arr[st.peek()]>=arr[i])
            {
                st.pop();
            }
            nse[i]=st.empty()?n:st.peek();
            st.push(i);
        }
        return nse;
    }
    public int[] findPSEE(int[] arr) {
        int n=arr.length;
        int psee[]=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++)
        {
            while(!st.empty() && arr[st.peek()]>arr[i])
            {
                st.pop();
            }
            psee[i]=st.empty()?-1:st.peek();
            st.push(i);
        }
        return psee;
    }
    public long sumSubarrayMaxs(int[] arr) {
        int n=arr.length;
        int nle[]=new int[n];
        int plee[]=new int[n];
        long total=0;
        nle=findNLE(arr);
        plee=findPLEE(arr);
        for(int i=0;i<n;i++)
        {
            int left=i-plee[i];
            int right=nle[i]-i;
            total=total+(right*left*1L*arr[i]);
        }
        return total;
    }
    public int[] findNLE(int[] arr) {
        int n=arr.length;
        int nle[]=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--)
        {
            while(!st.empty() && arr[st.peek()]<=arr[i])
            {
                st.pop();
            }
            nle[i]=st.empty()?n:st.peek();
            st.push(i);
        }
        return nle;
    }
    public int[] findPLEE(int[] arr) {
        int n=arr.length;
        int plee[]=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++)
        {
            while(!st.empty() && arr[st.peek()]<arr[i])
            {
                st.pop();
            }
            plee[i]=st.empty()?-1:st.peek();
            st.push(i);
        }
        return plee;
    }
}