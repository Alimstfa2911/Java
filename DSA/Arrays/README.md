###### HashSet 

No duplicates and may or may not in sorted - Hash Table

One null allowed

###### LinkedHashSet

No duplicates in sorted - HashSet + Linked List

One null allowed

###### TreeSet

No duplicates

Sorted order - Natural order or custom comparator

Null not allowed = NullPointerException

Red-Black-Tree ( Self Balancing tree)

ARRAY PRACTICE SHEET (Java)
EASY (Basic Array Manipulation)
#	Problem	Key Approaches	Time & Space Complexity
1	Reverse an array	Two pointers, Recursion	O(n)/O(1), O(n)/O(n)
2	Find max & min	Linear scan, Divide & Conquer	O(n)/O(1), O(n)/O(log n)
3	Check palindrome (string/array)	Two pointers, Reverse string	O(n)/O(1), O(n)/O(n)
4	Second largest element	Sort, Single pass	O(n log n)/O(1), O(n)/O(1)
5	Rotate array by k positions	Extra array, Reverse method	O(n)/O(n), O(n)/O(1)
6	Sum of all elements	Linear iteration	O(n)/O(1)
7	Count occurrences of an element	Linear scan	O(n)/O(1)
EASY → MEDIUM (Two Pointers / Sorting / Searching)
#	Problem	Key Approaches	Time & Space Complexity
8	Move zeros to end	Two pointers	O(n)/O(1)
9	Remove duplicates (sorted array)	Two pointers	O(n)/O(1)
10	Two sum (sorted array)	Two pointers	O(n)/O(1)
11	Merge two sorted arrays	Extra array, In-place merge	O(n+m)/O(n+m), O(n*m)?
12	Intersection of two arrays	HashSet, Two pointers	O(n+m)/O(n)
13	Pair with given sum	HashSet, Two pointers	O(n)/O(n), O(n log n)/O(1)
14	Majority element	HashMap, Moore’s Voting	O(n)/O(n), O(n)/O(1)
MEDIUM (Sliding Window / Prefix / Kadane)
#	Problem	Key Approaches	Time & Space Complexity
15	Maximum subarray sum	Kadane’s algorithm	O(n)/O(1)
16	Subarray with given sum	Sliding window (positive), Prefix sum	O(n)/O(1), O(n)/O(n)
17	Maximum product subarray	Dynamic tracking	O(n)/O(1)
18	Trapping Rain Water	Two pointers, Prefix/suffix arrays	O(n)/O(1), O(n)/O(n)
19	Sliding window maximum	Deque	O(n)/O(k)
MEDIUM → HARD (Advanced / Sorting / Greedy / Hashing)
#	Problem	Key Approaches	Time & Space Complexity
20	Dutch National Flag (sort 0,1,2)	Three pointers	O(n)/O(1)
21	Find missing number (1..n)	Sum formula, XOR	O(n)/O(1)
22	Find duplicates	HashSet, Floyd’s cycle detection	O(n)/O(n), O(n)/O(1)
23	Minimum swaps to sort array	Greedy + HashMap	O(n log n)/O(n)
24	Count inversions	Merge sort based	O(n log n)/O(n)
25	Maximum sum of i*arr[i]	Rotation + prefix sum	O(n)/O(1)
26	Merge intervals	Sorting + merging	O(n log n)/O(n)
27	Product of array except self	Prefix & suffix arrays	O(n)/O(n)
28	Longest consecutive sequence	HashSet	O(n)/O(n)
29	Subarray with max average	Sliding window	O(n)/O(1)


