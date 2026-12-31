class Solution {
    public int findCenter(int[][] edges) {
        int f = 0,s = 0;
        for(int i[] : edges){
            for(int j : i){
                if(edges[0][0] == j) f++;
                if(edges[0][1] == j) s++;
            }
        }
        return f > s ? edges[0][0] : edges[0][1];
    }
}