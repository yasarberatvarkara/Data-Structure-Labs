# Lab 7 · Queues and doubly linked lists

**Student:** Yaşar Berat Varkara  
**Student ID:** 230446011  
**Lab Date:** 27.12.2026

## Operation costs

| Data Structure Type | Operation                 | Best Case | Worst Case |
| --- | --- | --- | --- |
| Queue               | Enqueue (with rear)       | O(1)      | O(1) |
| Queue               | Dequeue                   | O(1)      | O(1) |
| Doubly Linked List  | Insert at end (with tail) | O(1)      | O(1) |
| Doubly Linked List  | Search by ID              | O(1)      | O(n) |
| Doubly Linked List  | Delete by ID              | O(1)      | O(n) |
| Selection Sort      | sorting                   | O(n^2)    | O(n^2) |
| Insertion Sort      | sorting                   | O(n)      | O(n^2) |

### Why do the sorting algorithms have different complexities?

**Selection sort** takes O(n²) in all cases.

Explanation: Even if the list is already sorted, Selection Sort must scan the entire remaining unsorted portion of the list in every pass to find the minimum element, resulting in the same number of comparisons regardless of the initial order.

**Insertion sort** takes O(n) in the best case.

Explanation: When the list is already sorted, each element is compared only once with its preceding element and no shifting is required, allowing the algorithm to finish in linear time.
