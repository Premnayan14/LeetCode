class Solution {
    public int differenceOfSum(int[] nums) {
        int dsum = 0, esum = 0;
        for(int n: nums){
            esum += n;
            while(n > 0){
                dsum += n%10;
                n = n/10;
            }
        }
        return Math.abs(esum - dsum);
    }
}