class Solution {
    public int secondHighest(String s) {
        int f = -1, sec = -1;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int d = c - '0';
                if(d > f){
                    sec = f;
                    f = d;
                } 
                else if(f > d && d > sec) sec = d;
            }
        }
        return sec;
    }
}   