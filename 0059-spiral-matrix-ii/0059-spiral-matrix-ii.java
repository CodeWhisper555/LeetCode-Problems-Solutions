class Solution {
    public int[][] generateMatrix(int n) {
        int l = 0, r = n - 1, b = n - 1, t = 0;
        int[][] res = new int[n][n];
        int a = 1;
        while(l <= r && t <= b) {
            for(int i = l; i <= r; i++) res[t][i] = a++;
            t++;

            for(int i = t; i <= b; i++) res[i][r] = a++;
            r--;

            if(t <= b) {
                for(int i = r; i >= l; i--) res[b][i] = a++;
                b--;
            }

            if(l <= r) {
                for(int i = b; i >= t; i--) res[i][l] = a++;
                l++;
            }
        }
        return res;
    }
}