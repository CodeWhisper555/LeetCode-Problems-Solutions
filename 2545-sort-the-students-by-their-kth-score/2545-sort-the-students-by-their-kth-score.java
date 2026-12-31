class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
        int n = score.length,m = score[0].length;
        int[][] res = new int[n][m];
        TreeMap<Integer,Integer> t = new TreeMap<>(Collections.reverseOrder());
        for(int i=0;i<n;i++){
            t.put(score[i][k],i);
        }
        int r = 0;
        for(int i : t.values()) res[r++] = score[i];
        return res;
    }
}