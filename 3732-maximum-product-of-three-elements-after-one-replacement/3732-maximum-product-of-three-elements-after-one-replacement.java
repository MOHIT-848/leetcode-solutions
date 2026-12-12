import java.util.*;
class Solution {
    public long maxProduct(int[] nums) {
        for(int i =0;i<nums.length;i++){
            nums[i]= Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long prod=1;
        for(int i= nums.length-1;i>=nums.length-3;i--){
            if(i==nums.length-3){
                nums[i]=100000;
            }
            prod*=nums[i];
        }
        return prod;
    }
}