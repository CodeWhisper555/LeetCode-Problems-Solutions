class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int n = matrix.length,m = matrix[0].length;
        List<Integer> res = new ArrayList<>();
        HashSet<Integer> h = new HashSet<>();
        for(int i=0;i<n;i++){
            int min = Integer.MAX_VALUE;
            for(int j=0;j<m;j++){
                min = Math.min(min,matrix[i][j]);
            }
            h.add(min);
        }

        for(int j=0;j<m;j++){
            int max = Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                max = Math.max(max,matrix[i][j]);
            }
            if(h.contains(max)) res.add(max);
        }
        return res;
    }
}