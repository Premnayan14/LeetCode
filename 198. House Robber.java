class Solution {
    public int rob(int[] nums) {
        //  int a=0; int b=0;
        // for(int i=1;i<nums.length;i++){
        //     if(nums[i] >= nums[i-1] && nums[i] >=nums[i+1]){
        //         a+=nums[i];
        //     }else{
        //         b+=nums[i];
        //     }
        // }
        // return Math.max(a,b);
        
        int prev2 = 0; // Max money up to house i - 2
        int prev1 = 0; // Max money up to house i - 1

        for (int num : nums) {
            int current = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;

    }
}