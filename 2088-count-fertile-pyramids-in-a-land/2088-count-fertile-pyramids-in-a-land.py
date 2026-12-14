class Solution(object):
    def countPyramids(self, grid):
        """
        :type grid: List[List[int]]
        :rtype: int
        """
        m, n = len(grid), len(grid[0])
        total = 0

        # 1. Normal pyramids: apex at (r, c), expanding downward
        dp = [[0] * n for _ in range(m)]
        for r in range(m - 1, -1, -1):
            for c in range(n):
                if grid[r][c] == 1:
                    dp[r][c] = 1
                    if r + 1 < m and c - 1 >= 0 and c + 1 < n and grid[r + 1][c] == 1:
                        dp[r][c] = 1 + min(dp[r + 1][c - 1], dp[r + 1][c + 1])
                    if dp[r][c] > 1:
                        total += dp[r][c] - 1

        # 2. Inverse pyramids: apex at (r, c), expanding upward
        inv_dp = [[0] * n for _ in range(m)]
        for r in range(m):
            for c in range(n):
                if grid[r][c] == 1:
                    inv_dp[r][c] = 1
                    if r - 1 >= 0 and c - 1 >= 0 and c + 1 < n and grid[r - 1][c] == 1:
                        inv_dp[r][c] = 1 + min(inv_dp[r - 1][c - 1], inv_dp[r - 1][c + 1])
                    if inv_dp[r][c] > 1:
                        total += inv_dp[r][c] - 1

        return total