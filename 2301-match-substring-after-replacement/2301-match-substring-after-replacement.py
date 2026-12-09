from collections import defaultdict


class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        allowed: dict[str, set[str]] = defaultdict(set)
        for old_ch, new_ch in mappings:
            allowed[old_ch].add(new_ch)

        n, m = len(s), len(sub)
        if m > n:
            return False

        for start in range(n - m + 1):
            matched = True
            for offset in range(m):
                sub_ch = sub[offset]
                s_ch = s[start + offset]
                if sub_ch != s_ch and s_ch not in allowed[sub_ch]:
                    matched = False
                    break
            if matched:
                return True

        return False