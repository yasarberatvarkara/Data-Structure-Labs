# Lab 6 · Browser history and recursion

**Student:** Yaşar Berat Varkara  
**Student ID:** 230446011  
**Lab Date:** 26.12.2026

## A. Operation costs

| Operation                 | Singly Linked List | Doubly Linked List | Stack                | Queue |
| --- | --- | --- | --- | --- |
| Insert at beginning       | O(1)               | O(1)               | O(1) (push)          | Not supported (N/A) |
| Insert at end             | O(n)               | O(1)               | Not supported (N/A)  | O(1) (enqueue) |
| Delete from beginning     | O(1)               | O(1)               | O(1) (pop)           | O(1) (dequeue) |
| Delete from end           | O(n)               | O(1)               | Not supported (N/A)  | Not supported (N/A) |
| Access the middle element | O(n)               | O(n)               | Not supported / O(n) | Not supported / O(n) |
| Search for a value        | O(n)               | O(n)               | O(n)                 | O(n) |
| Peek at first/top element | O(1)               | O(1)               | O(1)                 | O(1) |

## B. Analyze the Following Scenarios

### Scenario 1

**Chosen Data Structure:** Stack (a Singly Linked List also supports this, but Stack is the most appropriate ADT since inserting and deleting exclusively at the beginning follows the LIFO principle).

**Time Complexity:** Both insertion (`push`) and deletion (`pop`) at the beginning take **O(1)** time because they only update the `top` (or `head`) reference.

### Scenario 2

**Chosen Data Structure:** Doubly Linked List (with `head` and `tail` references).

**Why it is more suitable than a Singly Linked List:** Each node in a Doubly Linked List stores both `next` and `prev` pointers, enabling O(1) navigation both forward and backward through the playlist. Additionally, having a `tail` pointer and `prev` references allows removing the last song directly without traversing the entire list.

**Complexity of deleting the last element:**

**Doubly Linked List:** O(1)

**Singly Linked List:** O(n) (requires traversing from `head` to find the second-to-last node).

### Scenario 3

**Chosen Data Structure:** Queue.

**Time Complexities:** Insertion (`enqueue` at `rear`) is **O(1)**, and deletion (`dequeue` from `front`) is **O(1)**.

**Why a Stack is inappropriate:** A Stack follows the LIFO (Last-In, First-Out) principle, meaning the most recently submitted document would be printed first while earlier documents wait at the bottom. A printer requires FIFO (First-In, First-Out) ordering.

---

## C. Analyze the Sequence

**a. Time complexity of each operation:**
1. Insert 5 at the beginning: **O(1)**
2. Insert 60 at the end: **O(n)**
3. Delete the node containing 30: **O(n)**
4. Search for 40: **O(n)**
5. Delete the last node: **O(n)**
6. Access the middle element: **O(n)**

**b. Which operations require traversing the list?**
Operations **2, 3, 4, 5, and 6** require traversing the list. Only operation 1 (insert at the beginning) does not require traversal.

**c. How would the complexity of deleting the last node change if this were a doubly linked list with both head and tail references?**
The complexity would improve from **O(n) to O(1)**. With a `tail` pointer and a `prev` reference on each node, the last node can be removed directly by updating `tail` to `tail.prev` without traversing the list.

**d. If the list contains 10,000 elements instead of 5, which operations become significantly more expensive?**
All **O(n)** operations (**2, 3, 4, 5, and 6**) become significantly more expensive because their execution time scales linearly with the number of elements. Operation 1 remains **O(1)** and is unaffected by the list size.
