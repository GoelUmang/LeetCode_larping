class Solution {
    public int[][] findFarmland(int[][] land) {
        /* m x n
        0 -> forested
        1 -> farmland


        if we see one
        store its start and end cordinates
        //when its bottom and right is 0 ie the end 
        // so (start, end, i , j ) store it and reset the start and end
        */
        List<int[]> farmland = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        //marking
       
        for(int row = 0; row < m ; row++ ){
            
            for(int col = 0; col < n; col++){
                int curr = land[row][col];

                if(curr != 1) continue;
                // Skip if current cell is not a top-left corner
                if (row > 0 && land[row - 1][col] == 1) continue;
                if (col > 0 && land[row][col - 1] == 1) continue;
                
                int bottom = row;
                int right = col;
                
                //if we have the right 1 ie it aint the right 1
                while(right + 1 < n && land[row][right+1] == 1){
                    right++;
                }

                while(bottom + 1 < m && land[bottom + 1][col] == 1){
                    bottom++;
                }

                farmland.add(new int[]{row,col,bottom,right});

            }
        }
        return farmland.toArray(new int[farmland.size()][]);
    }
}