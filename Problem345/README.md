
# [345. Reverse Vowels of a String](https://leetcode.com/problems/reverse-vowels-of-a-string/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

---

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `a`, `e`, `i`, `o`, and `u`, and they can appear in both lower and upper cases, more than once.

All non-vowel characters must remain in their original positions.

---

### Example 1:

```text
Input:
String s = "IceCreAm";

Output: "AceCreIm"
```

**Explanation:**

The vowels in the original string are `I`, `e`, `e`, and `A`.

Reverse the order of the vowels while keeping all other characters in their original positions.

```text
Original:         I c e C r e A m
Collected vowels: I   e     e A
Reversed vowels:  A   e     e I
Result:           A c e C r e I m
```

### Example 2:

```text
Input:
String s = "leetcode";

Output: "leotcede"
```

**Explanation:**

Collect all vowels from the original string, reverse them, and place them back into their original vowel positions.

```text
Original:         l e e t c o d e
Collected vowels:   e e     o   e
Reversed vowels:    e o     e   e
Result:           l e o t c e d e
```

---

### Constraints:

- `1 <= s.length <= 3 * 10^5`
- `s` consists of printable ASCII characters.

---

### Follow-up:

Can you solve the problem using the Two Pointers technique without storing the vowels in a separate StringBuilder?
