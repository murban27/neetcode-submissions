class Solution {
    public void islandsAndTreasure(int[][] grid) {
        
        Queue<Integer[]> deque=new ArrayDeque<>();
        final int maxValue=Integer.MAX_VALUE;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[i].length;j++)
            {
                if(grid[i][j]==0)
                {
                    deque.add(new Integer[]{i,j});
                }
            }
        }
        Integer[] values;
        Integer[][]visited=new Integer[grid.length][grid[0].length];
        int[][] directions = {
                {1, 0},   // move down
                {-1, 0},  // move up
                {0, 1},   // move right
                {0, -1}   // move left
        };

        while(!deque.isEmpty())
        {
            values=deque.poll();
            int row=values[0];
            int column=values[1];
          for(int [] d :directions)
          {
            int r=row+d[0];
            int c=column+d[1];
           if(r>=0&&r<grid.length&&c<grid[0].length&&c>=0&&grid[r][c]==maxValue)
              {
                  grid[r][c]=grid[row][column]+1;
                  deque.add(new Integer[]{r,c});
              }
          }
        }
    }
}
