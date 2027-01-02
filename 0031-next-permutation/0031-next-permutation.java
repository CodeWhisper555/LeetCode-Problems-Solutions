class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length,p = n - 2;
        while(p >= 0 && nums[p] >= nums[p+1]) p--;
        if(p >= 0){
            int r = n - 1;
            while(nums[r] <= nums[p]) r--;
            swap(nums,p,r);
        }
        rev(nums,p+1,n-1);
    }
    void swap(int[] nums,int p,int r){
        int t = nums[p];
        nums[p] = nums[r];
        nums[r] = t;
    }
    void rev(int[] nums,int i,int j){
        while(i < j){
            swap(nums,i++,j--);
        }
    }
}