# Java Number Theory Tools
This repository contains two small Java command-line utilities for basic number theory operations.

### Euklid
Euklid computes:
- the greatest common divisor (GCD / ggT) of two integers `a` and `b`
- the Bézout coefficients `x` and `y` such that  
  `a*x + b*y = gcd(a, b)`

It also prints the intermediate steps of the extended Euclidean algorithm in a table format.

### Chinese Remainder
ChineseRemainder solves a system of three congruences of the form:
```
x ≡ b1 (mod n1)
x ≡ b2 (mod n2)
x ≡ b3 (mod n3)
```
under the condition that n1, n2, and n3 are pairwise coprime.

## 🚀 How to run
Compile and run from the command line:

#### Euklid
```bash
javac Euklid.java
java Euklid p1 p2
```
Replace p1 and p2 with any two integers.

#### Chinese Remainder
```bash
javac ChineseRemainder.java
java ChineseRemainder b1 n1 b2 n2 b3 n3
```
Replace b1, n1, b2, n2, b3, n3 with integers.
The integers n1, n2 and n3 has to be pairwise coprime.

## 🧩 Requirements
- Java 17+
- Runs in any terminal
