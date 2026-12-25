class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        // if(x==1)return 1;
        int n=0;
        int a=x;
        while(a>0){
            n+=a%10;
            a/=10;
        }
        if(x%n==0){
            return n;
        }else{  
            return -1;
        }
    }
}