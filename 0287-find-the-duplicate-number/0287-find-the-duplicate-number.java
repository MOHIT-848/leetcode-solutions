class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        int p1=0;
        int p2=1;
        while(p2<nums.length&& p1<nums.length){
            if(nums[p1]==nums[p2]){
                return nums[p1];
            }
            p1++;
            p2++;
        }
        return 0;
    }
}