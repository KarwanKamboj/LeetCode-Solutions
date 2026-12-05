import java.util.*;

class Solution {

    static class State {
        int r, c;
        int energy;
        int mask;
        int dist;

        State(int r, int c, int energy, int mask, int dist) {
            this.r = r;
            this.c = c;
            this.energy = energy;
            this.mask = mask;
            this.dist = dist;
        }
    }

    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int startR = -1;
        int startC = -1;

        int[][] litterId = new int[m][n];

        for (int[] row : litterId) {
            Arrays.fill(row, -1);
        }

        int litterCount = 0;

        // Find S and assign a bit to every L.
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                char ch = classroom[r].charAt(c);

                if (ch == 'S') {
                    startR = r;
                    startC = c;
                } else if (ch == 'L') {
                    litterId[r][c] = litterCount++;
                }
            }
        }

        // No litter to collect.
        if (litterCount == 0) {
            return 0;
        }

        int fullMask = (1 << litterCount) - 1;

        boolean[][][][] visited =
            new boolean[m][n][energy + 1][1 << litterCount];

        Queue<State> queue = new ArrayDeque<>();

        queue.offer(
            new State(startR, startC, energy, 0, 0)
        );

        visited[startR][startC][energy][0] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            State cur = queue.poll();

            /*
             * If energy is 0, we cannot make another move.
             * We can still finish here if all litter was collected.
             */
            if (cur.energy == 0) {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = cur.r + dr[d];
                int nc = cur.c + dc[d];

                // Outside the grid.
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                // Obstacle.
                if (classroom[nr].charAt(nc) == 'X') {
                    continue;
                }

                // One move consumes one energy.
                int newEnergy = cur.energy - 1;

                char cell = classroom[nr].charAt(nc);

                // Reset energy when entering R.
                if (cell == 'R') {
                    newEnergy = energy;
                }

                int newMask = cur.mask;

                // Collect litter.
                if (cell == 'L') {
                    int id = litterId[nr][nc];
                    newMask |= (1 << id);
                }

                int newDist = cur.dist + 1;

                // All litter collected.
                if (newMask == fullMask) {
                    return newDist;
                }

                if (!visited[nr][nc][newEnergy][newMask]) {
                    visited[nr][nc][newEnergy][newMask] = true;

                    queue.offer(
                        new State(
                            nr,
                            nc,
                            newEnergy,
                            newMask,
                            newDist
                        )
                    );
                }
            }
        }

        return -1;
    }
}