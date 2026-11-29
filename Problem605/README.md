# [605. Can Place Flowers](https://leetcode.com/problems/can-place-flowers/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)

---

You have a long flowerbed in which some of the plots are planted, and some are not. However, flowers cannot be planted in **adjacent** plots.

Given an integer array `flowerbed` containing `0`'s and `1`'s, where:

- `0` means empty.
- `1` means not empty.

Given an integer `n`, return `true` if `n` new flowers can be planted in the `flowerbed` without violating the no-adjacent-flowers rule, and `false` otherwise.

---

### Example 1:

```text
Input:
int[] flowerbed = {1, 0, 0, 0, 1};
int n = 1;

Output: true
```

**Explanation:**

A new flower can be planted at index `2` because both adjacent plots are empty.

```text
Index:           0  1  2  3  4
Before planting: 1  0  0  0  1
After planting:  1  0  1  0  1
                       ↑
                   New flower
```

One new flower can be planted without violating the no-adjacent-flowers rule.

Therefore, return `true`.

### Example 2:

```text
Input:
int[] flowerbed = {1, 0, 0, 0, 1};
int n = 2;

Output: false
```

**Explanation:**

Only one new flower can be planted at index `2`.

```text
Index:           0  1  2  3  4
Before planting: 1  0  0  0  1
After planting:  1  0  1  0  1
```

There are no remaining valid positions for another flower.

```text
Required flowers: 2
Planted flowers:  1
Remaining:        1
```

Since two new flowers cannot be planted without violating the no-adjacent-flowers rule, return `false`.

---

### Constraints:

- `1 <= flowerbed.length <= 2 * 10^4`
- `flowerbed[i]` is `0` or `1`.
- There are no two adjacent flowers in `flowerbed`.
- `0 <= n <= flowerbed.length`