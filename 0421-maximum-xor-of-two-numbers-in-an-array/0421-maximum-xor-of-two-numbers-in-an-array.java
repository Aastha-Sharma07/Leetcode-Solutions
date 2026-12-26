class Solution {
    static class TrieNode{
            TrieNode[] children = new TrieNode[2];
        }

    public int findMaximumXOR(int[] nums) {
        TrieNode root = new TrieNode();

        for(int num: nums){
            TrieNode curr = root;
            
            for(int i=30; i>=0; i--){
                int bit = (num>>i)&1;

                if(curr.children[bit] == null){
                    curr.children[bit] = new TrieNode();
                }
                curr = curr.children[bit];
            }
        }
        int maxXor = 0;
        for(int num:nums){
            TrieNode curr = root;
            int currXor = 0;
            
            for (int i = 30; i >= 0; i--){
                int bit = (num >> i) & 1;
                int opposite = 1 - bit;

                if (curr.children[opposite] != null) {
                    currXor |= (1 << i);
                    curr = curr.children[opposite];
                } else {
                    curr = curr.children[bit];
                }
            }

            maxXor = Math.max(maxXor, currXor);
        }

        return maxXor;
        
    }
}