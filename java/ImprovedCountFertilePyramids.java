class Solution {
    public int countPyramids(int[][] grid) {
        int total = countDownward(grid);

        int rows = grid.length;
        int[][] mirrored = new int[rows][];
        for (int i = 0; i < rows; i++) {
            mirrored[i] = grid[rows - 1 - i].clone();
        }
        total += countDownward(mirrored);

        return total;
    }

    private int countDownward(int[][] grid) {
        if (grid == null || grid.length < 2) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        if (cols < 3) {
            return 0;
        }

        int[][] dp = new int[rows][cols];
        int count = 0;

        for (int i = rows - 2; i >= 0; i--) {
            for (int j = 1; j < cols - 1; j++) {
                if (grid[i][j] == 1
                        && grid[i + 1][j - 1] == 1
                        && grid[i + 1][j] == 1
                        && grid[i + 1][j + 1] == 1) {

                    int minBelow = Math.min(
                        dp[i + 1][j - 1],
                        Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                    );
                    dp[i][j] = 1 + minBelow;
                    count += dp[i][j];
                }
            }
        }

        return count;
    }
}