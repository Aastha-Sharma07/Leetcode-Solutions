class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int count = target - 'a';
        for(char ch: letters){
            if(ch-'a' > count){
                return ch;
            }
        }
        return letters[0];
    }
}