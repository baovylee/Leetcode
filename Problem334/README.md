# [334. Increasing Triplet Subsequence](https://leetcode.com/problems/increasing-triplet-subsequence/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-orange)

---

You are given an integer array `nums`.

Return `true` if there exists a triple of indices `(i, j, k)` such that `i < j < k` and `nums[i] < nums[j] < nums[k]`.

If no such indices exist, return `false`.

---

### Example 1:

```text
Input:
int[] nums = {1, 2, 3, 4, 5};

Output: true
```

**Explanation:**

Any triplet where `i < j < k` is valid because the array is strictly increasing.

```text
Indices:  0 < 1 < 2
Values:   1 < 2 < 3

Result:   true
```

### Example 2:

```text
Input:
int[] nums = {5, 4, 3, 2, 1};

Output: false
```

**Explanation:**

The array is strictly decreasing, so no increasing triplet exists.

```text
Values:  5 > 4 > 3 > 2 > 1

Result:  false
```

### Example 3:

```text
Input:
int[] nums = {2, 1, 5, 0, 4, 6};

Output: true
```

**Explanation:**

One of the valid triplets is `(1, 4, 5)` because `nums[1] < nums[4] < nums[5]`.

```text
Index:  0  1  2  3  4  5
Value:  2  1  5  0  4  6
           ^        ^  ^

Indices:  1 < 4 < 5
Values:   1 < 4 < 6

Result:   true
```

The elements do not need to be consecutive, but their original order must be preserved.

---

### Constraints:

- `1 <= nums.length <= 5 * 10^5`
- `-2^31 <= nums[i] <= 2^31 - 1`

### Follow-up:

Can you implement a solution that runs in `O(n)` time complexity and `O(1)` space complexity?
