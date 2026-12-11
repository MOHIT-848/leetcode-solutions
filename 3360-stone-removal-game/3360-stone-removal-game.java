class Solution {
    public boolean canAliceWin(int n) {
       int rem =10;
       int moves=0;
       if(n<10){
        return false;
       }
       while(n>=rem && rem>0){
         n-=rem;
         rem--;
         moves++;
        

       }
   
       return moves%2==1;
    }
}