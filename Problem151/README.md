# [151. Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange)

---

Given an input string `s`, reverse the order of the words.

A word is defined as a sequence of non-space characters. The words in `s` will be separated by at least one space.

Return a string of the words in reverse order concatenated by a single space.

Note that `s` may contain leading spaces, trailing spaces, or multiple spaces between two words. The returned string should only have a single space separating the words and no extra spaces.

---

### Example 1:

```text
Input:
String s = "the sky is blue";

Output: "blue is sky the"
```

**Explanation:**

Reverse the order of the words without reversing the characters inside each word.

```text
Original:  the  sky  is  blue
Reversed:  blue is   sky the
```

### Example 2:

```text
Input:
String s = "  hello world  ";

Output: "world hello"
```

**Explanation:**

Remove the leading and trailing spaces, then reverse the order of the words.

```text
Original:       "  hello world  "
Remove spaces:  "hello world"
Reversed:       "world hello"
```

The reversed string should not contain leading or trailing spaces.

### Example 3:

```text
Input:
String s = "a good   example";

Output: "example good a"
```

**Explanation:**

Multiple spaces between words must be reduced to a single space.

```text
Original:       "a good   example"
Reversed:       "example good a"
```

---

### Constraints:

- `1 <= s.length <= 10^4`
- `s` contains English letters (uppercase and lowercase), digits, and spaces.
- There is at least one word in `s`.

---

### Follow-up:

If the string data type is mutable in your language, can you solve it in-place with `O(1)` extra space?