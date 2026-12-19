# [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)

---

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

**Note:** You must do this in-place without making a copy of the array.

---

### Example 1:

```text
Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
```

**Explanation:** All zeroes are moved to the end of the array while maintaining the original order of the non-zero elements.

### Example 2:

```text
Input: nums = [0]
Output: [0]
```

### Example 3:

```text
Input: nums = [0,0,1,2,3]
Output: [1,2,3,0,0]
```

### Example 4:

```text
Input: nums = [1,2,3,4,5]
Output: [1,2,3,4,5]
```

### Example 5:

```text
Input: nums = [-1,0,-2,0,3]
Output: [-1,-2,3,0,0]
```

---

### Constraints:

- `1 <= nums.length <= 10^4`
- `-2^31 <= nums[i] <= 2^31 - 1`

### Follow-up:

Could you minimize the total number of operations done?