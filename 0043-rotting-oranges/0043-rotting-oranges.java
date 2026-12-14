class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        
        int fresh = 0;
        int mintues = 0;
        Queue<int[]>q = new LinkedList<>();

        for(int i = 0 ;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }

        int dir[][] = {
            {-1,0},//uo
            {1,0},//down
            {0,-1},//left
            {0,1} //right

        };

        while(!q.isEmpty() && fresh>0){
            int size = q.size();

            for(int i = 0 ;i<size;i++){
                int curr[] = q.remove();

                int r = curr[0];
                int c = curr[1];

                for(int d[] : dir){
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if(nr >= 0 && nr < n && nc >= 0 && nc<m && grid[nr][nc]==1){
                        grid[nr][nc] = 2;
                        fresh--;

                        q.offer(new int[]{nr,nc});
                    }
                }
            }
            mintues++;
        }
                return fresh == 0 ? mintues : -1;

    }
}