# Pattern-Wise DSA in Java 

A structured collection of Data Structures & Algorithms (DSA) solutions written in **Java** using **Eclipse IDE**. Each problem is implemented as a standalone runnable class with `main()` test cases, time/space complexity notes, and pattern-based mental triggers.

---

## Sub-Patterns Covered

1. **Same-Direction Write Pointer (`i` scans, `j` tracks write position):** In-place array filtering and partitioning without extra space.
2. **Opposite-Direction Two Pointers (`left = 0`, `right = n - 1`):** Converging from both ends on sorted arrays to hit target sums or orderings.
3. **Fix-One + Two Pointers (3Sum Family):** Reducing triplet problems to $O(n^2)$ by sorting, fixing one element, and running two pointers on the remainder.

---

## Solved Problems Checklist

| # | Problem | LeetCode | Sub-Pattern | Time | Space | File |
| :--- | :--- | :---: | :--- | :---: | :---: | :--- |
| 1 | Two Sum | [LC 1](https://leetcode.com/problems/two-sum/) | HashMap / Complement Lookup | $O(n)$ | $O(n)$ | `TwoSum.java` |
| 2 | Move Zeroes | [LC 283](https://leetcode.com/problems/move-zeroes/) | Same-Direction Write Pointer | $O(n)$ | $O(1)$ | `MoveZeroes.java` |
| 3 | Remove Element | [LC 27](https://leetcode.com/problems/remove-element/) | Same-Direction Write Pointer | $O(n)$ | $O(1)$ | `RemoveElement.java` |
| 4 | Remove Duplicates from Sorted Array | [LC 26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Same-Direction Write Pointer | $O(n)$ | $O(1)$ | `RemoveDuplicates.java` |
| 5 | Squares of a Sorted Array | [LC 977](https://leetcode.com/problems/squares-of-a-sorted-array/) | Opposite-Direction Pointers | $O(n)$ | $O(n)$ | `SquaresOfSortedArray.java` |
| 6 | Maximum Subarray With Equal Products | [LC 3411](https://leetcode.com/problems/maximum-subarray-with-equal-products/) | Subarray Math (GCD / LCM) | $O(n^2)$ | $O(1)$ | `MaxSubarrayEqualProducts.java` |
| 7 | Roman to Integer | [LC 13](https://leetcode.com/problems/roman-to-integer/) | Left-to-Right Lookahead | $O(n)$ | $O(1)$ | `RomanToInteger.java` |
| 8 | 3Sum | [LC 15](https://leetcode.com/problems/3sum/) | Sort + Fix `i` + Two Pointers | $O(n^2)$ | $O(1)$ | `ThreeSum.java` |
| 9 | 3Sum Closest | [LC 16](https://leetcode.com/problems/3sum-closest/) | Sort + Fix `i` + Two Pointers | $O(n^2)$ | $O(1)$ | `ThreeSumClosest.java` |
| 10 | 3Sum Smaller | [LC 259](https://leetcode.com/problems/3sum-smaller/) | Sort + Fix `i` + Range Count | $O(n^2)$ | $O(1)$ | `ThreeSumSmaller.java` |

---

## Project Structure (Eclipse IDE)

```text
TwoPointers-DSA-Java/
├── src/
│   └── twopointers/
│       ├── TwoSum.java
│       ├── MoveZeroes.java
│       ├── RemoveElement.java
│       ├── RemoveDuplicates.java
│       ├── SquaresOfSortedArray.java
│       ├── MaxSubarrayEqualProducts.java
│       ├── RomanToInteger.java
│       ├── ThreeSum.java
│       ├── ThreeSumClosest.java
│       └── ThreeSumSmaller.java
├── .gitignore
└── README.md