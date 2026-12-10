class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=operations.length;
        int[] index = new int[1000001];
        for(int i=0; i<nums.length; i++){
            index[nums[i]]=i;
        }
        for(int i=0; i<n; i++){
            int idx=index[operations[i][0]];
            nums[idx]=operations[i][1];
            index[operations[i][1]]=idx;
        }
        return nums;
    }
}