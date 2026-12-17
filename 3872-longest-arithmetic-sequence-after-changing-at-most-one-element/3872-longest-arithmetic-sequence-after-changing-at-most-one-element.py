class Solution(object):
    def longestArithmetic(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n = len(nums)
        if n <= 2:
            return n

        # left[i]: length of longest arithmetic subarray ending at i
        left = [1] * n
        left[1] = 2
        for i in range(2, n):
            if nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]:
                left[i] = left[i - 1] + 1
            else:
                left[i] = 2

        # right[i]: length of longest arithmetic subarray starting at i
        right = [1] * n
        right[n - 2] = 2
        for i in range(n - 3, -1, -1):
            if nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]:
                right[i] = right[i + 1] + 1
            else:
                right[i] = 2

        # Base case: no replacement, or extend a single run by 1 element
        ans = max(left)
        if ans < n:
            ans = max(ans, max(left) + 1)
            ans = max(ans, max(right) + 1)

        # Bridge case: replace nums[i] between i - 1 and i + 1
        for i in range(1, n - 1):
            diff = nums[i + 1] - nums[i - 1]
            if diff % 2 != 0:
                continue

            d = diff // 2

            # Valid length of arithmetic run ending at i - 1 with step d
            if i >= 2 and nums[i - 1] - nums[i - 2] == d:
                l_len = left[i - 1]
            else:
                l_len = 1

            # Valid length of arithmetic run starting at i + 1 with step d
            if i + 2 < n and nums[i + 2] - nums[i + 1] == d:
                r_len = right[i + 1]
            else:
                r_len = 1

            ans = max(ans, l_len + 1 + r_len)

        return ans