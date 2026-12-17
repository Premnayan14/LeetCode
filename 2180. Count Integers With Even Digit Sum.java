class Solution {
    public int countEven(int num) {
        int count = 0;
        for(int i = 1; i <= num; i++) {
            int sum = 0;
            int digit = i;
            while(digit > 0) {
                int last = digit % 10;
                sum += last;
                digit /= 10;
            }
            if(sum % 2 == 0) {
                count++;
            }
        }
        return count;      
    }
}