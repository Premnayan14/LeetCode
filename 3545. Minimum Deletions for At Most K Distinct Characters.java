class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        for(int i=0;i<s.length();i++){
            int a=s.charAt(i)-97;
            arr[a]++;
        }
        int dis=0;
        for(int i=0;i<26;i++){
            if(arr[i]!=0)dis++;
        }
        // System.out.println(dis);
        Arrays.sort(arr);
        int ans=0;
        for(int i=25-k;i>=0;i--){
            if(arr[i]!=0)ans+=arr[i];
        }
        return ans;
    }
}