class Solution {
    public int countPyramids(int[][] grid) {
        
        return count(grid, false) + count(grid, true);
    }

    private int count(int[][] grid, boolean bottomUp) {
        int m = grid.length, n = grid[0].length;
        int total = 0;
        int[] prev = new int[n];

        for (int k = 0; k < m; k++) {
            int[] row = grid[bottomUp ? m - 1 - k : k];
            
            int[] cur = row.clone();

            
            for (int j = 1; j < n - 1; j++) {
                if (row[j] == 1) {
                    cur[j] = Math.min(prev[j], Math.min(prev[j - 1], prev[j + 1])) + 1;
                    total += cur[j] - 1;
                }
            }
            prev = cur;
        }
        return total;
    }
}