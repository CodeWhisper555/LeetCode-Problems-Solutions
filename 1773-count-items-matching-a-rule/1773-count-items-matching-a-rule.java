class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int c = 0;
        for(List<String> sl : items){
            if(ruleKey.equals("type") && sl.get(0).equals(ruleValue)) c++;
            else if(ruleKey.equals("color") && sl.get(1).equals(ruleValue)) c++;
            else if(ruleKey.equals("name") && sl.get(2).equals(ruleValue)) c++;
        }
        return c;
    }
}