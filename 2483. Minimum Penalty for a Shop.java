class Solution {
    public int bestClosingTime(String customers) {
        // int penalty=Integer.Max_Value();
        // int arr[]=new int[customers.length()];
        int ans=0;
        int mp=0;
        int t=0;
        for(int i=0;i<customers.length();i++){
            char ch = customers.charAt(i);
            t+=ch=='Y'?-1:1;
            if(t<mp){
                ans=i+1;
                mp=t;
            }
        }
        return ans;
    }
}