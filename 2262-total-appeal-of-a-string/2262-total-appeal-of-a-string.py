class Solution(object):
    def appealSum(self, s):
        """
        :type s: str
        :rtype: int
        """
        last = [-1] * 26
        curr = 0
        total = 0

        for i, ch in enumerate(s):
            idx = ord(ch) - ord('a')
            curr += i - last[idx]
            last[idx] = i
            total += curr

        return total