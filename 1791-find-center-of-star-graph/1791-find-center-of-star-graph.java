class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int[] i : edges){
            for(int j : i){
                m.put(j,m.getOrDefault(j,0)+1);
            }
        }
        int r = 0,f=0;
        for(int i : m.keySet()){
            if(m.get(i) > f){
                f = m.get(i);
                r = i;
            }
        }
        return r;
    }
}