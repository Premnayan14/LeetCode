class Solution {
    public boolean judgeCircle(String moves) {
        int run = 0;
        for(char ch : moves.toCharArray()) {
            if( ch == 'R') {
                run++;
            }
            if(ch == 'L') {
                run--;
            }
            if(ch == 'U') {
                run += 10;
            }
            if(ch == 'D') {
                run -= 10;
            }
        }
        return run == 0;
    }
}