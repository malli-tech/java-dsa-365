class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        List<List<Integer>> l = new ArrayList<>();
        k = k % (m * n);
        for (int p = 0; p < k; p++) {
            int temp = grid[m-1][n-1];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int x = grid[i][j];
                    grid[i][j] = temp;
                    temp = x;
                }
            }
        }
        for (int i = 0; i < m; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(grid[i][j]);
            }
            l.add(row);
        }
        return l;
    }
}