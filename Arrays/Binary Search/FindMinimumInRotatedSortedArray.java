class Solution {
    public int findMin(int[] nums) {
        int r = nums.length-1;
        int l = 0;
        int ans = -1;
        int end = nums[nums.length-1];
        while(l<=r){
            int m = l+(r-l)/2;
            if(nums[m]<=end){
                ans = nums[m];
                r = m-1;

            }else{
                l = m+1;
            }
        }
        return ans;
        
    }
}