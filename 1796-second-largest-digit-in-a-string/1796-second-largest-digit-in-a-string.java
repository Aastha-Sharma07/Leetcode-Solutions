class Solution {
    public int secondHighest(String s) {
        int mx1=-1;
        int mx2 = -1;

        for(char ch: s.toCharArray()){
            char let = (char)(ch-'a');
            if(!Character.isDigit(ch)){
                continue;
            }
            int digit = ch-'0';
            if(digit>mx1){
                mx2 = mx1;
                mx1 = digit;
            }
            else if(digit>mx2 && digit != mx1){
                mx2 = digit;
            }
        }
        return mx2;
    }
}