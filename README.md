# Stacks in Java

Both examples use an ArrayDeque as a last-in, first-out stack.

## Valid Parentheses

Push the expected closing bracket for each opening bracket. A closing bracket must match the top of the stack. In `([)]`, the stack expects `]` when it sees `)`, so the method returns false. The empty string is valid. Characters outside the six bracket symbols are invalid.

## Daily Temperatures

For each day, return the number of days until a strictly warmer temperature, or zero if none follows. Store unresolved day indices on a stack. Their temperatures are nonincreasing from bottom to top. A warmer day resolves every cooler day at the top. Equal temperatures stay on the stack.

## Big O complexity

| Example | Time | Auxiliary space | Output space |
| --- | --- | --- | --- |
| Valid Parentheses | O(n) | O(d), up to O(n) | O(1) |
| Daily Temperatures | O(n) | O(n) | O(n) |

Here n is the input length and d is the maximum number of unmatched openings held at once. The nested loop in Daily Temperatures takes linear time in total because each index is pushed once and popped at most once.

## Run

```sh
javac StackExamples.java
java StackExamples
```

Expected output

```text
true
false
[1, 1, 4, 2, 1, 1, 0, 0]
```
