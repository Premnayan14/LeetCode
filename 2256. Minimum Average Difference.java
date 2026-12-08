class Solution {
    public int minimumAverageDifference(int[] nums) {
        long fs=nums[0]; int ans=0; long min=Long.MAX_VALUE;
        long ls=0;
        for(int nu:nums){
            ls+=nu;
            // System.out.println(ls);
        }
        int n=nums.length;
        for(int i=0;i<n;i++){
            long leftavg=fs/(i+1);
            long rightavg=(i==n-1) ? 0 : (ls-fs) / (n-i-1);
            long s=Math.abs(leftavg - rightavg);
            if(s<min){
                min=s;
                ans=i;
                // System.out.println(s);
                // System.out.println(ans);
            }
            // (i<n-1)?fs+=nums[i+1]:fs+=0;
            if(i<n-1){
                fs+=nums[i+1];
            }
        }
        return ans;
    }
}