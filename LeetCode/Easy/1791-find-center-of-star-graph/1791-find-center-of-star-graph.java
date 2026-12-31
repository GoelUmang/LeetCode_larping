class Solution {
    public int findCenter(int[][] edges) {
        if(edges[0][0] == edges[1][0]) return edges[0][0];
        if(edges[0][0] == edges[1][1]) return edges[0][0];
        return edges[0][1];

        // //count the freq of the all the edges from i to n
        // int[] freq = new int[edges.length + 2];

        // for(int[] edge : edges){
        //     freq[edge[0]]++;
        //     freq[edge[1]]++;
        //     if(freq[edge[0]] == edges.length) return edge[0];
        //     if(freq[edge[1]] == edges.length) return edge[1];
        // }
        // return 0;
    }
}