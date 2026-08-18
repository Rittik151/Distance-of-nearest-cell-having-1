import java.util.*;

class Distance_of_nearest_cell_having_1 {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] ans = new int[n][m];
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                ans[i][j] = -1;
                if (grid[i][j] == 1) {
                    q.add(new int[]{i, j, 0});
                    ans[i][j] = 0;
                }
            }
        }

        int[][] dirs = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int i = cur[0], j = cur[1], dist = cur[2];

            for (int[] d : dirs) {
                int x = i + d[0];
                int y = j + d[1];

                if (x >= 0 && y >= 0 && x < n && y < m && ans[x][y] == -1) {
                    ans[x][y] = dist + 1;
                    q.add(new int[]{x, y, dist + 1});
                }
            }
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                row.add(ans[i][j]);
            }
            result.add(row);
        }

        return result;
    }
}