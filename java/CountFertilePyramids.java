class Solution {
    public int countPyramids(int[][] grid) {
        int output = 0;

        // 1. Piramidi rivolte verso il basso
        output += pyramidalPlot(grid);

        // 2. Piramidi rivolte verso l'alto (specchiando verticalmente la griglia)
        int rows = grid.length;
        int[][] mirrored = new int[rows][];
        for (int i = 0; i < rows; i++) {
            mirrored[i] = grid[rows - 1 - i].clone();
        }
        output += pyramidalPlot(mirrored);

        return output;
    }

    private int pyramidalPlot(int[][] grid) {
        if (grid == null || grid.length < 2) {
            return 0;
        }

        int out = 0;
        int rows = grid.length;

        for (int i = 0; i < rows - 1; i++) {
            int cols = grid[i].length;
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != 1) {
                    continue;
                }

                // Prova piramidi di altezza crescente: depth = 1, 2, 3...
                for (int depth = 1; i + depth < rows; depth++) {
                    int left = j - depth;
                    int right = j + depth;
                    int nextRow = i + depth;

                    // Controlla i bordi laterali della riga sottostante
                    if (left < 0 || right >= grid[nextRow].length) {
                        break;
                    }

                    // Verifica che tutta la base alla riga i + depth sia composta da 1
                    if (!allOnes(grid[nextRow], left, right)) {
                        break;
                    }

                    out++;
                }
            }
        }

        return out;
    }

    private boolean allOnes(int[] row, int start, int end) {
        for (int c = start; c <= end; c++) {
            if (row[c] != 1) {
                return false;
            }
        }
        return true;
    }
}