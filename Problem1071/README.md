# [1071. Greatest Common Divisor of Strings](https://leetcode.com/problems/greatest-common-divisor-of-strings/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)

---

For two strings `s` and `t`, we say "`t` divides `s`" if and only if `s = t + t + ... + t` (i.e., `t` is concatenated with itself one or more times).

Given two strings `str1` and `str2`, return the largest string `x` such that `x` divides both `str1` and `str2`.

---

### Example 1:

```text
Input:
String str1 = "ABCABC";
String str2 = "ABC";

Output: "ABC"
```

**Explanation:**

The string `"ABC"` can be repeated to form both `str1` and `str2`.

```text
str1:  ABC + ABC = ABCABC
str2:  ABC       = ABC

GCD:   ABC
```

### Example 2:

```text
Input:
String str1 = "ABABAB";
String str2 = "ABAB";

Output: "AB"
```

**Explanation:**

The string `"AB"` is the largest string that can be repeated to form both `str1` and `str2`.

```text
str1:  AB + AB + AB = ABABAB
str2:  AB + AB      = ABAB

GCD:   AB
```

### Example 3:

```text
Input:
String str1 = "LEET";
String str2 = "CODE";

Output: ""
```

**Explanation:**

There is no common string that can be repeated to form both `str1` and `str2`.

```text
str1:  LEET
str2:  CODE

GCD:   ""
```

### Example 4:

```text
Input:
String str1 = "AAAAAB";
String str2 = "AAA";

Output: ""
```

**Explanation:**

Although `"AAA"` can be repeated to match the length of `str1`, it cannot reproduce its exact content.

```text
str1:           AAAAAB
str2:           AAA

AAA + AAA:      AAAAAA
Expected str1:  AAAAAB

GCD:            ""
```

There is no common divisor string, so an empty string is returned.

---

### Constraints:

- `1 <= str1.length, str2.length <= 1000`
- `str1` and `str2` consist of uppercase English letters.