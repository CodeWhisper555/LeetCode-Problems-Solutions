class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res =  new ArrayList<>();
        List<Integer> ss = new ArrayList<>();
        subset(nums,0,res,ss);
        return res;
    }
    void subset(int[] n,int id,List<List<Integer>> r,List<Integer> ss){
        if(id == n.length){
            r.add(new ArrayList<>(ss));
            return;
        }
        ss.add(n[id]);
        subset(n,id+1,r,ss);
        ss.remove(ss.size()-1);
        subset(n,id+1,r,ss);
    }
}