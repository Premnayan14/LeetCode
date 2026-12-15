class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int evenIdx = 0;
        int oddIdx = 1;
        int[] res = new int[nums.length];

        for(int digit : nums) {
            if(digit % 2 == 0) {
                res[evenIdx] = digit;
                evenIdx += 2;
            }else{
                res[oddIdx] = digit;
                oddIdx += 2;
            }
        }

        return res;
    }
}