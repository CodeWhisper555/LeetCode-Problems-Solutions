class Solution {
    public void sortColors(int[] nums) {
        int r = 0,w = 0,b = 0;
        for(int i : nums){
            if(i ==0) r++;
            else if(i == 1) w++;
            else b++;
        }
        int idx = 0;
        for(;r>0;r--) nums[idx++] = 0;
        for(;w>0;w--) nums[idx++] = 1;
        for(;b>0;b--) nums[idx++] = 2;
    }
}