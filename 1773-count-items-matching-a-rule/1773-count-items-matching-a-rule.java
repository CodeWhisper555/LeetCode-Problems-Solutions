class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int c = 0;
        int idx = 0;
        if(ruleKey.equals("type")) idx = 0;
        else if(ruleKey.equals("color")) idx = 1;
        else if(ruleKey.equals("name")) idx = 2;
        for(List<String> sl : items){
            if(sl.get(idx).equals(ruleValue)) c++;
        }
        return c;
    }
}