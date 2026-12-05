class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int arr[]=new int[nums.length];
        int i=0;
        for(int n:nums){
            if(n%2==0){
                arr[i]=n;
                i++;
            }
        }
        for(int n:nums){
            if(n%2!=0){
                arr[i]=n;
                i++;
            }
        }
        return arr;
    }
}