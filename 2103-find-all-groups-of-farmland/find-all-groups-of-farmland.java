import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {

                if (land[row][col] == 1 &&
                    (row == 0 || land[row - 1][col] == 0) &&
                    (col == 0 || land[row][col - 1] == 0)) {

                    int bottomRow = row;
                    int rightCol = col;

                    // Find bottom row
                    while (bottomRow + 1 < m &&
                           land[bottomRow + 1][col] == 1) {
                        bottomRow++;
                    }

                    // Find right column
                    while (rightCol + 1 < n &&
                           land[row][rightCol + 1] == 1) {
                        rightCol++;
                    }

                    result.add(new int[]{
                        row, col, bottomRow, rightCol
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}