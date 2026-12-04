# [3884. First Matching Character From Both Ends](https://leetcode.com/problems/first-matching-character-from-both-ends/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)

---

Given a string `s` containing `n` lowercase English letters, compare characters at symmetric positions from both ends of the string.

Find the first index `i` that satisfies:

`s[i] == s[n - i - 1]`

Return the smallest matching index, or `-1` when no matching pair exists.

---

### Example 1:

```text
Input:
String s = "abcacbd";

Output: 1
```

**Explanation:**

Compare characters from opposite ends of the string.

```text
Index:      0  1  2  3  4  5  6
Characters: a  b  c  a  c  b  d
               ↑           ↑
             Match       Match
```

```text
i = 0: s[0] = 'a', s[6] = 'd' -> Not equal
i = 1: s[1] = 'b', s[5] = 'b' -> Equal
```

The first matching pair is found at index `1`.

Therefore, return `1`.

### Example 2:

```text
Input:
String s = "abc";

Output: 1
```

**Explanation:**

```text
Index:      0  1  2
Characters: a  b  c
               ↑
             Match
```

```text
i = 0: s[0] = 'a', s[2] = 'c' -> Not equal
i = 1: s[1] = 'b', s[1] = 'b' -> Equal
```

Since the string has an odd length, the middle character is compared with itself.

Therefore, return `1`.

### Example 3:

```text
Input:
String s = "abcdab";

Output: -1
```

**Explanation:**

```text
Index:      0  1  2  3  4  5
Characters: a  b  c  d  a  b
```

```text
i = 0: s[0] = 'a', s[5] = 'b' -> Not equal
i = 1: s[1] = 'b', s[4] = 'a' -> Not equal
i = 2: s[2] = 'c', s[3] = 'd' -> Not equal
```

None of the symmetric character pairs match.

Therefore, return `-1`.

---

### Constraints:

- `1 <= n == s.length <= 100`
- Only lowercase English letters are allowed in `s`.
