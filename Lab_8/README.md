# CENG201 · Lab 8 — Merge sort and Quickselect

**Student:** Yaşar Berat Varkara  
**Student ID:** 230446011  
**Lab Date:** 28.12.2026

| Exercise | Task | Entry point |
| --- | --- | --- |
| 1 | Minimize the difference between chocolate packet sizes | [`ChocolateDistribution`](Exercise1/src/ChocolateDistribution.java) |
| 2 | Find the k-th smallest and largest values | [`QuickSelectKSmallLarge`](Exercise2/src/QuickSelectKSmallLarge.java) |

Written answers: [answers](Exercise1/src/answers.md)

## Run with JDK 21

Open a terminal in this lab folder. Compile once, then run the exercise you want.

```sh
javac -encoding UTF-8 -d out Exercise1/src/ChocolateDistribution.java Exercise2/src/QuickSelectKSmallLarge.java
java -cp out ChocolateDistribution
java -cp out QuickSelectKSmallLarge
```

Sample input for `ChocolateDistribution`: `7 7 3 2 4 9 12 56 3`

Sample input for `QuickSelectKSmallLarge`: `6 7 10 4 3 20 15 3`
