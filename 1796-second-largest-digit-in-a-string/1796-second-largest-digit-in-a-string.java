class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                res.add(ch-'0');
            }
        }
        // Collections.sort(res);
        int mx1=-1;
        int mx2 = -1;
        for(int i=0; i<res.size(); i++){
            int num = res.get(i);
            if(num>mx1){
                mx2 = mx1;
                mx1 = num;
            }else if(num>mx2 && num != mx1){
                mx2 = num;
            } 
        }
        return mx2;
    }
}