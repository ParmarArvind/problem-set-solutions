
import java.util.*;

class Solution {
    class Pair {
        int first, second;

        Pair(int a, int b) {
            first = a;
            second = b;
        }
    }

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        ArrayList<int[]> result = new ArrayList<>();

        int[][] directions = {
            {0, 1}, {0, -1}, {-1, 0}, {1, 0}
        };

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    Queue<Pair> q = new LinkedList<>();

                    q.offer(new Pair(i, j));
                    land[i][j] = 0;

                    int bottomRow = i;
                    int bottomCol = j;

                    while (!q.isEmpty()) {

                        Pair p = q.poll();

                        for (int[] dir : directions) {

                            int new_i = p.first + dir[0];
                            int new_j = p.second + dir[1];

                            if (new_i < 0 || new_i >= m ||
                                new_j < 0 || new_j >= n ||
                                land[new_i][new_j] == 0) {
                                continue;
                            }

                            q.offer(new Pair(new_i, new_j));

                            land[new_i][new_j] = 0;

                            bottomRow = Math.max(new_i, bottomRow);
                            bottomCol = Math.max(new_j, bottomCol);
                        }
                    }

                    result.add(new int[]{
                        i, j, bottomRow, bottomCol
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
