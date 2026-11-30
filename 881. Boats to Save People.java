class Solution {
    public int numRescueBoats(int[] people, int limit) {
        // Arrays.sort(people);
        // int ans=people[0];
        // int c=0;
        // for(int i=1; i<people.length-1; i++){
        //     // if(people[i]+people[])
        //     if(ans+people[i] > limit){
        //         c++;
        //         ans=people[i];
        //     }else if(ans+people[i] == limit){
        //         c++;
        //         ans=people[i+1];
        //     }else{
        //         ans+=people[i];
        //     }
        // }
        // return c+1;
        Arrays.sort(people);
        int l=0; int r=people.length-1;
        int c=0;
        while(l <= r){
            if(people[l]+people[r]<=limit)l++;
            r--;
            c++;
        }
        return c;
    }
}