

# Distinct Numbers

**Platform:** CSES Problem Set

**Problem Link:** https://cses.fi/problemset/task/1621

**Topic:** Sorting and Searching

**Difficulty:** Easy

## 1. Problem Understanding

Given an array of n integers, find the number of distinct values in the array.

## 2. Approach: Using Set

My approach is to use a set to store all the distinct elements.

First, I iterate through the input array and insert each element into the set.

Since a set automatically stores only unique elements, duplicate values are ignored.

After processing all elements, I return the size of the set, which represents the number of distinct elements.

## 3. Complexity Analysis

- **Time Complexity:** O(n log n)
  - Inserting one element into a set takes O(log n).
  - We insert n elements, resulting in O(n log n).

- **Space Complexity:** O(n)
  - In the worst case, all elements are unique.

## 4. Alternative Approaches

- Sorting + unique: O(n log n)
- Unordered Set: Expected O(n)

## 5. Key Takeaways

- A set automatically maintains unique elements.
- C++ set is implemented using a balanced BST.
- Insertion takes O(log n) time.

## 6. Review

- [x] Solved using set
- [x] Explained the approach
- [x] Analyzed time complexity
- [x] Analyzed space complexity
- [ ] Re-solve without looking at the solution

## 7. Interview Questions

1. Why does set insertion take O(log n)?
2. What is the difference between set and unordered_set?
3. What is the worst-case complexity of unordered_set?
4. How would you solve this problem without using extra space?
