class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int c = 0;
        HashMap<String,Integer> m = new HashMap<>();
        m.put("color",1);
        m.put("type",0);
        m.put("name",2);
        for(List<String> sl : items){
            if(sl.get(m.get(ruleKey)).equals(ruleValue)) c++;
        }
        return c;
    }
}