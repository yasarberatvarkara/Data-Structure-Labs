# CENG201 · Lab 5 — Queues

**Student:** Yaşar Berat Varkara  
**Student ID:** 230446011  
**Lab Date:** 25.12.2026

| Exercise | Task | Entry point |
| --- | --- | --- |
| 1 | Use a fixed-capacity queue | [`exercise1.QueueDemo`](src/exercise1/QueueDemo.java) |
| 2 | Simulate three bank tellers and a waiting line | [`exercise2.BankDemo`](src/exercise2/BankDemo.java) |
| 3 | Test a string for palindromes with a stack and a queue | [`exercise3.PalindromeDemo`](src/exercise3/PalindromeDemo.java) |

## Run with JDK 21

Open a terminal in this lab folder. Compile once, then run the exercise you want.

```sh
javac -encoding UTF-8 -d out src/exercise1/Queue.java src/exercise1/QueueDemo.java src/exercise2/Bank.java src/exercise2/BankDemo.java src/exercise2/Node.java src/exercise2/Queue.java src/exercise3/PalindromeDemo.java src/exercise3/Queue.java src/exercise3/Stack.java
java -cp out exercise1.QueueDemo
java -cp out exercise2.BankDemo
java -cp out exercise3.PalindromeDemo
```

Sample input for `exercise3.PalindromeDemo`: `level`

## Source

The original solution files credit İlke Deniz Karakaş. Exercise 1 uses circular indexing so that removing an item frees a slot for the next insertion.
