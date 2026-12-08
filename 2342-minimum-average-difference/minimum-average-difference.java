class Solution {
    public int minimumAverageDifference(int[] nums) {
        long c=0;
        for(int i=nums.length-1;i>=0;i--) {
            c+=nums[i];
        }
        long ls=0;
        int ind=0;
        long res=Long.MAX_VALUE;
        for(int i=0;i<nums.length;i++) {
            c-=nums[i];
            ls+=nums[i];
            long y=nums.length-i-1;
            if(y==0) y=1;
            long t=Math.abs((ls/(i+1))-(c/y));
            if(t<res) {
                ind=i;
                res=t;
            }
        }
        return ind;

    }
}