class Solution {
    public boolean isAnagram(String s, String t) {
        int ar1[]=new int[26];
        int ar2[]=new int[26];
        if(s.length()!=t.length())return false;
        for(int i=0; i<s.length();i++){
            // int a=s.charAt(i)-'a';
            // ar1[a]++;
            ar1[s.charAt(i)-'a']++;
            // int b=t.charAt(i)-'a';
            // ar2[b]++;
            ar2[t.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(ar1[i]!=ar2[i])return false;
        }
        return true;
               
    }
}