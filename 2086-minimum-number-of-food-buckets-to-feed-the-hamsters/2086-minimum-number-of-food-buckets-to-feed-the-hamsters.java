class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int res=0;
        int i=0;
        while (i<n){
            if(hamsters.charAt(i)=='H'){
                if( i+1<n && hamsters.charAt(i+1)=='.'){
                    res+=1;
                    i+=2;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    res+=1;
                }
                else{
                    return -1;
                }
            }
            i+=1;
        }
        return res;
    }
}