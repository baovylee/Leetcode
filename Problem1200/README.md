# [1200. Minimum Absolute Difference](https://leetcode.com/problems/minimum-absolute-difference/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)

---

Given an array of distinct integers `arr`, find all pairs of elements with the minimum absolute difference of any two elements.

Return a list of pairs in ascending order, where each pair `[a, b]` satisfies:

- `a` and `b` are elements of `arr`.
- `a < b`.
- `b - a` is equal to the minimum absolute difference of any two elements in `arr`.

---

### Example 1:

```text
Input:
int[] arr = {4, 2, 1, 3};

Output: [[1, 2], [2, 3], [3, 4]]
```

**Explanation:**

First, sort the array in ascending order.

```text
Before sorting: [4, 2, 1, 3]
After sorting:  [1, 2, 3, 4]
```

Calculate the difference between adjacent elements.

```text
2 - 1 = 1
3 - 2 = 1
4 - 3 = 1
```

The minimum absolute difference is `1`.

All three pairs have the same minimum difference.

Therefore, return `[[1, 2], [2, 3], [3, 4]]`.

### Example 2:

```text
Input:
int[] arr = {1, 3, 6, 10, 15};

Output: [[1, 3]]
```

**Explanation:**

The array is already sorted.

Calculate the difference between adjacent elements.

```text
3  - 1  = 2
6  - 3  = 3
10 - 6  = 4
15 - 10 = 5
```

The minimum absolute difference is `2`.

Only the pair `[1, 3]` satisfies the condition.

Therefore, return `[[1, 3]]`.

### Example 3:

```text
Input:
int[] arr = {3, 8, -10, 23, 19, -4, -14, 27};

Output: [[-14, -10], [19, 23], [23, 27]]
```

**Explanation:**

First, sort the array in ascending order.

```text
Before sorting:
[3, 8, -10, 23, 19, -4, -14, 27]

After sorting:
[-14, -10, -4, 3, 8, 19, 23, 27]
```

Calculate the difference between adjacent elements.

```text
-10 - (-14) = 4
-4  - (-10) = 6
3   - (-4)  = 7
8   - 3     = 5
19  - 8     = 11
23  - 19    = 4
27  - 23    = 4
```

The minimum absolute difference is `4`.

There are three pairs that satisfy the condition.

Therefore, return `[[-14, -10], [19, 23], [23, 27]]`.

---

### Constraints:

- `2 <= arr.length <= 10^5`
- `-10^6 <= arr[i] <= 10^6`
- All integers in `arr` are distinct.
