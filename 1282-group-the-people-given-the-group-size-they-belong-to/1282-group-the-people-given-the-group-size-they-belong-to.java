class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        int n = groupSizes.length;
        List<List<Integer>> res = new ArrayList<>();
        HashMap<Integer,List<Integer>> m = new HashMap<>();
        for(int i=0;i<n;i++){
            int s = groupSizes[i];
            if(!m.containsKey(s)) m.put(s,new ArrayList<>());
            m.get(s).add(i);
            if(m.get(s).size() == s){
                res.add(m.get(s));
                m.put(s,new ArrayList<>());
            }
        }
        return res;
    }
}