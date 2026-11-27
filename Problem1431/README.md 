# [1431. Kids With the Greatest Number of Candies](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)

---

There are `n` kids with candies. You are given an integer array `candies`, where `candies[i]` represents the number of candies the `ith` kid has, and an integer `extraCandies`, representing the number of extra candies you have.

Return a boolean array `result` of length `n`, where `result[i]` is `true` if, after giving the `ith` kid all the `extraCandies`, they will have the greatest number of candies among all the kids, or `false` otherwise.

Note that multiple kids can have the greatest number of candies.

---

### Example 1:

```text
Input:
int[] candies = {2, 3, 5, 1, 3};
int extraCandies = 3;

Output: [true, true, true, false, true]
```

**Explanation:**

The greatest number of candies is `5`.

```text
Kid 1: 2 + 3 = 5 >= 5 → true
Kid 2: 3 + 3 = 6 >= 5 → true
Kid 3: 5 + 3 = 8 >= 5 → true
Kid 4: 1 + 3 = 4 <  5 → false
Kid 5: 3 + 3 = 6 >= 5 → true

Result: [true, true, true, false, true]
```

### Example 2:

```text
Input:
int[] candies = {4, 2, 1, 1, 2};
int extraCandies = 1;

Output: [true, false, false, false, false]
```

**Explanation:**

The greatest number of candies is `4`.

```text
Kid 1: 4 + 1 = 5 >= 4 → true
Kid 2: 2 + 1 = 3 <  4 → false
Kid 3: 1 + 1 = 2 <  4 → false
Kid 4: 1 + 1 = 2 <  4 → false
Kid 5: 2 + 1 = 3 <  4 → false

Result: [true, false, false, false, false]
```

### Example 3:

```text
Input:
int[] candies = {12, 1, 12};
int extraCandies = 10;

Output: [true, false, true]
```

**Explanation:**

The greatest number of candies is `12`.

```text
Kid 1: 12 + 10 = 22 >= 12 → true
Kid 2:  1 + 10 = 11 <  12 → false
Kid 3: 12 + 10 = 22 >= 12 → true

Result: [true, false, true]
```

---

### Constraints:

- `n == candies.length`
- `2 <= n <= 100`
- `1 <= candies[i] <= 100`
- `1 <= extraCandies <= 50`