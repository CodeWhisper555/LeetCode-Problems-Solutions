class Solution {
    public int[] separateDigits(int[] nums) {
        StringBuilder s = new StringBuilder();
        for(int i : nums ) s.append(i);
        int[] res = new int[s.length()];
        for(int i=0;i<s.length();i++){
            res[i] = s.charAt(i) - '0';
        }
        return res;
    }
}