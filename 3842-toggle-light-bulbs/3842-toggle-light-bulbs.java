import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] state = new boolean[101];
        Arrays.fill(state,false);
        for(int bulb: bulbs){
            state[bulb] = !state[bulb];
        }

        List<Integer> result = new ArrayList<>();

        for(int i=1; i<state.length;i++){
            if(state[i]){
                result.add(i);
            }
        }
        return result;
    }
}