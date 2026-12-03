class Solution {
    public int minFallingPathSum(int[][] grid) {
        int n = grid.length;
        int max = Integer.MAX_VALUE;

        int[] curr = new int[n];
        int[] minExceptCurrCol = new int[n];

        for (int i = 0; i < n; i++) {
            int min1 = max;
            int min2 = max;

            for (int j = 0; j < n; j++) {
                int num = minExceptCurrCol[j] + grid[i][j];
                curr[j] = num;
                if (min1 > num) {
                    min2 = min1;
                    min1 = num;
                } else if (min2 > num) {
                    min2 = num;
                }
            }

            for (int j = 0; j < n; j++) {
                int num = curr[j];
                if (min1 == num) {
                    minExceptCurrCol[j] = min2;
                } else {
                    minExceptCurrCol[j] = min1;
                }
            }
        }

        int res = max;
        for (int num : curr) {
            res = Math.min(res, num);
        }

        return res;
    }
}