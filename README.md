# Java Fundamentals

Java exercises I worked on in 2019 and 2020 while learning the language at Otto von Guericke University Magdeburg. I reorganised the code and fixed several bugs in December 2026, with help from an AI assistant (Claude).

## Contents

| Package | What is inside |
|---|---|
| `algorithms` | Armstrong numbers, greatest common divisor, array tasks, QuickSort, MergeSort, palindrome check with a stack |
| `datastructures` | Linked nodes, binary tree node, graph as adjacency matrix |
| `vehicles` | Abstract class, inheritance and an interface (`Bus`, `Car`, `Motorcycle`) |
| `shapes` | A small inheritance example with a circle |
| `practice` | Short textbook exercises: BMI, leap year, Collatz, selection sort and others |

## Run it

You need JDK 11 or newer. In Git Bash, macOS or Linux:

```bash
javac -encoding UTF-8 -d out $(find src test -name "*.java")
java -cp out AllTests
java -cp out algorithms.Sorting
```

In IntelliJ IDEA, open the folder and mark `src` as Sources Root and `test` as Test Sources Root.
