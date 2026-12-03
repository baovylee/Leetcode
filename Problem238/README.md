# [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

---

Given an integer array `nums`, return an array `answer` such that `answer[i]` is equal to the product of all the elements of `nums` except `nums[i]`.

You must write an algorithm that runs in `O(n)` time and does not use the division operation.

---

### Example 1:

```text
Input:
int[] nums = {1, 2, 3, 4};

Output: [24, 12, 8, 6]
```

**Explanation:**

For each index, calculate the product of all elements except the element at the current index.

```text
Index:       0   1   2   3
nums:        1   2   3   4

answer[0] = 2 * 3 * 4 = 24
answer[1] = 1 * 3 * 4 = 12
answer[2] = 1 * 2 * 4 = 8
answer[3] = 1 * 2 * 3 = 6
```

Using the Prefix and Suffix Product approach:

```text
Index:       0   1   2   3
nums:        1   2   3   4
prefix:      1   1   2   6
suffix:     24  12   4   1
answer:     24  12   8   6
```

Each element in the answer array is calculated by multiplying the prefix product and the suffix product at the same index.

```text
answer[0] = 1 * 24 = 24
answer[1] = 1 * 12 = 12
answer[2] = 2 * 4  = 8
answer[3] = 6 * 1  = 6
```

Therefore, return `[24, 12, 8, 6]`.

### Example 2:

```text
Input:
int[] nums = {-1, 1, 0, -3, 3};

Output: [0, 0, 9, 0, 0]
```

**Explanation:**

The array contains a zero at index `2`.

For every other index, the product includes zero, so the result is zero.

```text
Index:       0   1   2   3   4
nums:       -1   1   0  -3   3

answer[0] =  1 * 0 * -3 * 3 = 0
answer[1] = -1 * 0 * -3 * 3 = 0
answer[2] = -1 * 1 * -3 * 3 = 9
answer[3] = -1 * 1 *  0 * 3 = 0
answer[4] = -1 * 1 *  0 * -3 = 0
```

Using the Prefix and Suffix Product approach:

```text
Index:       0   1   2   3   4
nums:       -1   1   0  -3   3
prefix:      1  -1  -1   0   0
suffix:      0   0  -9   3   1
answer:      0   0   9   0   0
```

Only index `2` has a non-zero result because the zero itself is excluded from the product.

Therefore, return `[0, 0, 9, 0, 0]`.

---

### Constraints:

- `2 <= nums.length <= 10^5`
- `-30 <= nums[i] <= 30`
- The product of any prefix or suffix of `nums` is guaranteed to fit in a 32-bit integer.
- The product of all elements except `nums[i]` is guaranteed to fit in a 32-bit integer.

### Follow-up:

Can you solve the problem in `O(1)` extra space complexity?

The output array does not count as extra space.
