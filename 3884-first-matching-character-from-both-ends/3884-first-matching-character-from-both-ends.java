class Solution {
    public int firstMatchingIndex(String s) {
        int mid= s.length()/2;
        for(int i=0;i<=mid;i++){
            if(s.charAt(i)== s.charAt(s.length()-i-1)){
                return i;
            }
        }
        return -1;
    }
}