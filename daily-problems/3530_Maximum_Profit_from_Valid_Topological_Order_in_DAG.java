class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] previous = new int[n];
        for(int[] edge : edges){
            previous[edge[1]] |= 1 << edge[0];
        }
        int[] forward = new int[1 << n];
        java.util.Arrays.fill(forward, -1);
        forward[0] = 0;
        for(int s = 0; s < 1 << n; ++s){
            if(forward[s] == -1){
                continue;
            }
            int position  = Integer.bitCount(s) + 1;
            for(int v = 0; v < n; ++v){
                if (((s >> v) & 1)  == 1 || (s & previous[v]) != previous[v]){
                    continue;
                }
                int t = s | (1 <<  v);
                forward[t] = Math.max(forward[t], forward[s] + position * score[v]);
            }
        }
        return forward[(1 << n) - 1];
    }
}